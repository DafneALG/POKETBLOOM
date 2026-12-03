package mx.edu.tesoem.g7s12.p_spinner;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/** Modelo inmutable: número, nombre y tipos cargados de WikiDex o de JSON. */
public final class Pokemon {
    private final int numero;
    private final String nombre;
    private final List<String> tipos;

    public Pokemon(int numero, String nombre, List<String> tipos) {
        this.numero = numero;
        this.nombre = nombre;
        this.tipos = Collections.unmodifiableList(new ArrayList<>(tipos));
    }
    public static Pokemon marcador(String texto) {
        return new Pokemon(0, texto, Collections.emptyList());
    }
    public boolean esMarcador() { return numero == 0; }
    public int getNumero() { return numero; }
    public String getNombre() { return nombre; }
    public List<String> getTipos() { return tipos; }
    public String getNumeroFormateado() { return String.format(Locale.ROOT, "#%04d", numero); }
    @Override public String toString() { return nombre; }
}
