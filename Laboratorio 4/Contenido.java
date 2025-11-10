public class Contenido {
    private String[] contenido;
    private String[] tipo = {"Artículos","Imagen","Video","Podcast"};

    public Contenido(String[] contenido) {
        this.contenido = contenido;
    }

    public String[] getTipo() {
        return tipo;
    }

    public String[] getContenido() {
        return contenido;
    }
}
