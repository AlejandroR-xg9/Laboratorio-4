import javax.swing.*;
import java.awt.*;


public class Main extends JFrame {
    private Usuario usuarioActual;
    private JPanel contentPanel;
    private JComboBox<String> tipoContenidoCombo;
    private JButton crearButton;
    private JButton verButton;
    private DefaultListModel<String> contentListModel;
    private JList<String> contentList;

    public Main() {
        setTitle("Sistema de Contenido");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        //Panel principal
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        //Panel login
        JPanel loginPanel = new JPanel();
        JTextField nombreField = new JTextField(15);
        JComboBox<String> tipoUsuarioCombo = new JComboBox<>(new String[]{"Admin", "Editor"});
        JButton loginButton = new JButton("Iniciar Sesión");
        
        loginPanel.add(new JLabel("Nombre:"));
        loginPanel.add(nombreField);
        loginPanel.add(new JLabel("Tipo:"));
        loginPanel.add(tipoUsuarioCombo);
        loginPanel.add(loginButton);

        //Panel de contenido
        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBorder(BorderFactory.createTitledBorder("Contenido"));

        // Lista de contenido
        contentListModel = new DefaultListModel<>();
        contentList = new JList<>(contentListModel);
        JScrollPane scrollPane = new JScrollPane(contentList);

        // Panel de acciones
        JPanel actionPanel = new JPanel();
        tipoContenidoCombo = new JComboBox<>(new Contenido(new String[]{}).getTipo());
        crearButton = new JButton("Crear");
        verButton = new JButton("Ver");

        actionPanel.add(tipoContenidoCombo);
        actionPanel.add(crearButton);
        actionPanel.add(verButton);

        contentPanel.add(scrollPane, BorderLayout.CENTER);
        contentPanel.add(actionPanel, BorderLayout.SOUTH);
        contentPanel.setVisible(false);

        mainPanel.add(loginPanel, BorderLayout.NORTH);
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        add(mainPanel);

        
        loginButton.addActionListener(e -> {
            String nombre = nombreField.getText();
            String tipo = (String) tipoUsuarioCombo.getSelectedItem();
            if (!nombre.trim().isEmpty()) {
                usuarioActual = new Usuario(nombre, tipo, 1);
                contentPanel.setVisible(true);
                loginPanel.setEnabled(false);
                actualizarPermisos();
            }
        });

        crearButton.addActionListener(e -> crearContenido());
        verButton.addActionListener(e -> verContenido());
    }

    private void actualizarPermisos() {
        Acciones acciones = new Acciones(usuarioActual.getNombre(), usuarioActual.getTipo(), usuarioActual.getId());
        acciones.AsignarAcciones(usuarioActual.getTipo());
        String[] accionesPermitidas = acciones.getAccionesUsuario();
        
        crearButton.setEnabled(false);
        for (String accion : accionesPermitidas) {
            if (accion.equals("Crear")) {
                crearButton.setEnabled(true);
                break;
            }
        }
    }

    private void crearContenido() {
        String tipo = (String) tipoContenidoCombo.getSelectedItem();
        String nombreContenido = JOptionPane.showInputDialog("Ingrese nombre del " + tipo + ":");
        if (nombreContenido != null && !nombreContenido.trim().isEmpty()) {
            contentListModel.addElement(tipo + ": " + nombreContenido);
        }
    }

    private void verContenido() {
        String selectedContent = contentList.getSelectedValue();
        if (selectedContent != null) {
            JDialog previewDialog = new JDialog(this, "Vista Previa", true);
            previewDialog.setSize(400, 300);
            previewDialog.setLocationRelativeTo(this);

            JPanel previewPanel = new JPanel(new BorderLayout());
            String tipo = selectedContent.split(":")[0].trim();

            if (tipo.equals("Imagen")) {
                JLabel imgLabel = new JLabel("Vista previa de imagen simulada");
                imgLabel.setHorizontalAlignment(JLabel.CENTER);
                previewPanel.add(imgLabel);
            } else if (tipo.equals("Video")) {
                JLabel videoLabel = new JLabel("Reproducción de video simulada");
                videoLabel.setHorizontalAlignment(JLabel.CENTER);
                previewPanel.add(videoLabel);
            } else {
                JTextArea textArea = new JTextArea(selectedContent);
                textArea.setEditable(false);
                previewPanel.add(new JScrollPane(textArea));
            }

            previewDialog.add(previewPanel);
            previewDialog.setVisible(true);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Main gui = new Main();
            gui.setVisible(true);
        });
    }
}