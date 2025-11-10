public class Acciones extends Usuario{
    private String[] accionesUsuario;
    private String[] acciones = {"Crear", "Editar", "Eliminar", "Ver", "Publicar"};
    

    public Acciones (String nombre, String tipo, int Id) {
        super(nombre, tipo, Id);
    }
    public void AsignarAcciones(String tipo) {
        if (getTipo().equals("Admin")) {
            accionesUsuario = acciones;
        } else if (getTipo().equals("Editor")) {
            accionesUsuario = new String[]{"Editar", "Ver", "Publicar"};
        }
    }

    public String[] getAccionesUsuario() {
        return accionesUsuario;
    }
}