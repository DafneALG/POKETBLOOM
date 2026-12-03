package mx.edu.tesoem.g7s12.p_spinner;

/** Contenido de una ficha WikiDex. */
public final class DetallePokemon {
    private final String titulo;
    private final String descripcion;
    private final String urlImagen;
    private final String urlPagina;
    public DetallePokemon(String titulo, String descripcion, String urlImagen, String urlPagina) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.urlImagen = urlImagen;
        this.urlPagina = urlPagina;
    }
    public String getTitulo() { return titulo; }
    public String getDescripcion() { return descripcion; }
    public String getUrlImagen() { return urlImagen; }
    public String getUrlPagina() { return urlPagina; }
}
