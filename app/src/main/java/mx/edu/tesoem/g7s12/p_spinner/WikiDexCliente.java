package mx.edu.tesoem.g7s12.p_spinner;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Cliente WikiDex basado en la arquitectura de la práctica 7 del profesor.
 * HTTP y JSON se procesan fuera del hilo principal; el callback se devuelve a UI.
 * Las páginas y el contenido de WikiDex pueden cambiar: el fallback local cubre fallos.
 */
public final class WikiDexCliente {
    public interface Respuesta<T> {
        void exito(T valor);
        void error(Exception error);
    }
    private interface Tarea<T> { T ejecutar() throws Exception; }

    private static final String API = "https://www.wikidex.net/api.php";
    private static final String AGENTE = "PokedexEvolution/1.0 (Android; practica academica)";
    private static final Pattern NUMERO = Pattern.compile(
            "^\\|(?:[^|\\n]*\\|)?\\s*(\\d{4})\\s*$", Pattern.MULTILINE);
    private static final Pattern NOMBRE = Pattern.compile(
            "^\\|(?:[^|\\n\\[]*\\|)?\\s*\\[\\[([^\\]|]+)", Pattern.MULTILINE);
    private static final Pattern TIPO = Pattern.compile("\\{\\{t2\\|([^}|]+)\\}\\}");

    private final ExecutorService pool = Executors.newFixedThreadPool(2);
    private final Handler principal = new Handler(Looper.getMainLooper());

    /** Consulta las plantillas de generaciones referidas por la lista nacional. */
    public void obtenerPokedex(Respuesta<List<Pokemon>> respuesta) {
        ejecutar(() -> {
            String uri = API + "?action=query&format=json&formatversion=2"
                    + "&generator=templates&titles=" + encode("Lista de Pokémon")
                    + "&gtlnamespace=0&gtllimit=50"
                    + "&prop=revisions&rvprop=content&rvslots=main";
            JSONArray paginas = new JSONObject(descargarTexto(uri))
                    .getJSONObject("query").getJSONArray("pages");
            Map<Integer, Pokemon> ordenados = new TreeMap<>();
            for (int i = 0; i < paginas.length(); i++) {
                JSONArray revisiones = paginas.getJSONObject(i).optJSONArray("revisions");
                if (revisiones == null || revisiones.length() == 0) continue;
                String wiki = revisiones.getJSONObject(0)
                        .getJSONObject("slots").getJSONObject("main").getString("content");
                extraerPokemon(wiki, ordenados);
            }
            if (ordenados.isEmpty()) throw new IOException("WikiDex devolvió una lista vacía");
            return new ArrayList<>(ordenados.values());
        }, respuesta);
    }

    /** Extrae las filas de las tablas WikiDex. */
    static void extraerPokemon(String wiki, Map<Integer, Pokemon> destino) {
        for (String fila : wiki.split("\\n\\|-")) {
            Matcher numero = NUMERO.matcher(fila);
            Matcher nombre = NOMBRE.matcher(fila);
            if (!numero.find() || !nombre.find()) continue;
            int id = Integer.parseInt(numero.group(1));
            List<String> tipos = new ArrayList<>();
            Matcher tipo = TIPO.matcher(fila);
            while (tipo.find()) tipos.add(tipo.group(1).trim());
            destino.put(id, new Pokemon(id, nombre.group(1).trim(), tipos));
        }
    }

    /** Consulta cuatro frases, foto y URL desde la API MediaWiki. */
    public void obtenerDetalle(String nombre, Respuesta<DetallePokemon> respuesta) {
        ejecutar(() -> {
            String uri = API + "?action=query&format=json&formatversion=2&redirects=1"
                    + "&prop=" + encode("extracts|pageimages|info")
                    + "&exintro=1&explaintext=1&exsentences=4"
                    + "&piprop=thumbnail&pithumbsize=480&inprop=url&titles=" + encode(nombre);
            JSONObject pagina = new JSONObject(descargarTexto(uri))
                    .getJSONObject("query").getJSONArray("pages").getJSONObject(0);
            if (pagina.optBoolean("missing")) throw new IOException("Sin artículo: " + nombre);
            JSONObject foto = pagina.optJSONObject("thumbnail");
            return new DetallePokemon(pagina.optString("title", nombre),
                    pagina.optString("extract", "").trim(),
                    foto == null ? null : foto.optString("source", null),
                    pagina.optString("fullurl", "https://www.wikidex.net/"));
        }, respuesta);
    }

    public void descargarImagen(String url, Respuesta<Bitmap> respuesta) {
        ejecutar(() -> {
            HttpURLConnection conexion = abrir(url);
            try (InputStream entrada = conexion.getInputStream()) {
                if (conexion.getResponseCode() != HttpURLConnection.HTTP_OK)
                    throw new IOException("Error al consultar imagen");
                Bitmap imagen = BitmapFactory.decodeStream(entrada);
                if (imagen == null) throw new IOException("Imagen inválida");
                return imagen;
            } finally {
                conexion.disconnect();
            }
        }, respuesta);
    }

    private <T> void ejecutar(Tarea<T> tarea, Respuesta<T> respuesta) {
        if (pool.isShutdown()) return;
        pool.execute(() -> {
            try {
                T dato = tarea.ejecutar();
                principal.post(() -> respuesta.exito(dato));
            } catch (Exception error) {
                principal.post(() -> respuesta.error(error));
            }
        });
    }

    public void cerrar() {
        pool.shutdownNow();
        principal.removeCallbacksAndMessages(null);
    }

    private static String descargarTexto(String url) throws IOException {
        HttpURLConnection conexion = abrir(url);
        try {
            if (conexion.getResponseCode() != HttpURLConnection.HTTP_OK)
                throw new IOException("Servidor HTTP " + conexion.getResponseCode());
            try (BufferedReader br = new BufferedReader(new InputStreamReader(
                    conexion.getInputStream(), StandardCharsets.UTF_8))) {
                StringBuilder texto = new StringBuilder();
                char[] buffer = new char[8192];
                int n;
                while ((n = br.read(buffer)) != -1) texto.append(buffer, 0, n);
                return texto.toString();
            }
        } finally {
            conexion.disconnect();
        }
    }

    private static HttpURLConnection abrir(String uri) throws IOException {
        HttpURLConnection conexion = (HttpURLConnection) new URL(uri).openConnection();
        conexion.setConnectTimeout(15000);
        conexion.setReadTimeout(15000);
        conexion.setRequestProperty("User-Agent", AGENTE);
        conexion.setRequestProperty("Accept", "application/json, */*");
        return conexion;
    }

    private static String encode(String valor) throws IOException {
        return URLEncoder.encode(valor, "UTF-8");
    }
}
