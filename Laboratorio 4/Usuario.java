public class Usuario {
    private int      Id;
    private String nombre;
    private String tipo;

    public Usuario(String nombre, String tipo,int Id) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.Id = Id;
    }

    public int getId() {
        return Id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }
}