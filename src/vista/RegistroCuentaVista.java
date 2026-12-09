package vista;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import controlador.RegistroCuentaControlador;

public class RegistroCuentaVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTextField txtUsername;
    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JTextField txtNombre;
    private JTextField txtApellidoPaterno;
    private JTextField txtApellidoMaterno;
    private JTextField txtGrupo;
    private JTextField txtSemestre;
    private JTextField txtEspecialidad;
    private JTextField txtTelefono;

    private JComboBox<String> cmbTipoCuenta;

    private JPanel panelFormulario;
    private GridBagConstraints gbc;

    public RegistroCuentaVista() {

        setTitle("Brain For All - Crear cuenta");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(450, 650);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel contenido = new JPanel(new BorderLayout(10, 10));
        contenido.setBorder(
            BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );

        JLabel titulo = new JLabel(
            "REGISTRO DE CUENTA",
            JLabel.CENTER
        );

        titulo.setFont(
            new java.awt.Font("Arial", java.awt.Font.BOLD, 20)
        );

        contenido.add(titulo, BorderLayout.NORTH);

        panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBorder(
            BorderFactory.createEmptyBorder(15, 5, 15, 5)
        );

        gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 5, 6, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        cmbTipoCuenta = new JComboBox<>(
        	    new String[]{"ALUMNO", "TUTOR", "RESPONSABLE"}
        	);

        	cmbTipoCuenta.addActionListener(
        	    e -> actualizarFormulario()
        	);

        	actualizarFormulario();

        contenido.add(panelFormulario, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel();

        JButton btnRegistrar = new JButton("Crear cuenta");
        JButton btnLimpiar = new JButton("Limpiar");
        JButton btnVolver = new JButton("Volver");

        btnRegistrar.addActionListener(e -> registrarCuenta());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnVolver.addActionListener(e -> dispose());

        panelBotones.add(btnRegistrar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnVolver);

        contenido.add(panelBotones, BorderLayout.SOUTH);

        add(contenido);
    }

    private void agregarCampo(
        String texto,
        java.awt.Component campo,
        int fila
    ) {

        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.weightx = 0.3;

        panelFormulario.add(new JLabel(texto), gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;

        panelFormulario.add(campo, gbc);
    }

    private void actualizarFormulario() {

        panelFormulario.removeAll();

        txtGrupo = null;
        txtSemestre = null;
        txtEspecialidad = null;
        txtTelefono = null;

        int fila = 0;

        agregarCampo("Tipo de cuenta:", cmbTipoCuenta, fila++);

        txtUsername = new JTextField(18);
        agregarCampo("Usuario:", txtUsername, fila++);

        txtEmail = new JTextField(18);
        agregarCampo("Correo:", txtEmail, fila++);

        txtPassword = new JPasswordField(18);
        agregarCampo("Contraseña:", txtPassword, fila++);

        panelFormulario.add(
            new JLabel("DATOS PERSONALES"),
            crearRestricciones(fila++, 2)
        );

        txtNombre = new JTextField(18);
        agregarCampo("Nombre:", txtNombre, fila++);

        txtApellidoPaterno = new JTextField(18);
        agregarCampo("Apellido paterno:", txtApellidoPaterno, fila++);

        txtApellidoMaterno = new JTextField(18);
        agregarCampo("Apellido materno:", txtApellidoMaterno, fila++);

        String tipo = (String) cmbTipoCuenta.getSelectedItem();

        if ("ALUMNO".equals(tipo)) {

            txtGrupo = new JTextField(18);
            agregarCampo("Grupo:", txtGrupo, fila++);

            txtSemestre = new JTextField(18);
            agregarCampo("Semestre:", txtSemestre, fila++);

        } else if ("TUTOR".equals(tipo)) {

            txtEspecialidad = new JTextField(18);
            agregarCampo("Especialidad:", txtEspecialidad, fila++);

            panelFormulario.add(
                new JLabel("La cuenta quedará pendiente de aprobación."),
                crearRestricciones(fila++, 2)
            );

        } else if ("RESPONSABLE".equals(tipo)) {

            txtTelefono = new JTextField(18);
            agregarCampo("Teléfono:", txtTelefono, fila++);

            panelFormulario.add(
                new JLabel(
                    "La vinculación con alumnos será realizada posteriormente."
                ),
                crearRestricciones(fila++, 2)
            );
        }

        panelFormulario.revalidate();
        panelFormulario.repaint();
    }

    private GridBagConstraints crearRestricciones(
        int fila,
        int columnas
    ) {

        GridBagConstraints restricciones = new GridBagConstraints();

        restricciones.gridx = 0;
        restricciones.gridy = fila;
        restricciones.gridwidth = columnas;
        restricciones.insets = new Insets(8, 5, 8, 5);
        restricciones.anchor = GridBagConstraints.WEST;

        return restricciones;
    }

    private void registrarCuenta() {

        String tipo = (String) cmbTipoCuenta.getSelectedItem();

        String username = txtUsername.getText().trim();
        String email = txtEmail.getText().trim();
        String password = new String(txtPassword.getPassword());

        String nombre = txtNombre.getText().trim();
        String apellidoPaterno = txtApellidoPaterno.getText().trim();
        String apellidoMaterno = txtApellidoMaterno.getText().trim();

        if (username.isEmpty() || email.isEmpty()
                || password.isEmpty() || nombre.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Completa los campos obligatorios.",
                "Datos incompletos",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if ("ALUMNO".equals(tipo)) {

            if (apellidoPaterno.isEmpty()
                    || apellidoMaterno.isEmpty()
                    || txtGrupo.getText().trim().isEmpty()
                    || txtSemestre.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Completa los apellidos, grupo y semestre.",
                    "Datos incompletos",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }
        }

        if ("TUTOR".equals(tipo)) {

            if (apellidoPaterno.isEmpty()
                    || apellidoMaterno.isEmpty()
                    || txtEspecialidad.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Completa los apellidos y la especialidad.",
                    "Datos incompletos",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }
        }

        if ("RESPONSABLE".equals(tipo)) {

            if (apellidoPaterno.isEmpty()
                    || apellidoMaterno.isEmpty()
                    || txtTelefono.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Completa los apellidos y el teléfono.",
                    "Datos incompletos",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }
        }

        String grupo = "";
        String semestre = "";
        String especialidad = "";
        String telefono = "";

        if ("ALUMNO".equals(tipo)) {
            grupo = txtGrupo.getText().trim();
            semestre = txtSemestre.getText().trim();
        }

        if ("TUTOR".equals(tipo)) {
            especialidad = txtEspecialidad.getText().trim();
        }

        if ("RESPONSABLE".equals(tipo)) {
            telefono = txtTelefono.getText().trim();
        }

        RegistroCuentaControlador controlador =
            new RegistroCuentaControlador();

        String resultado = controlador.registrarCuenta(
            tipo,
            username,
            email,
            password,
            nombre,
            apellidoPaterno,
            apellidoMaterno,
            grupo,
            semestre,
            especialidad,
            telefono
        );

        if (resultado.equals("Cuenta registrada correctamente.")) {

            JOptionPane.showMessageDialog(
                this,
                "Tu cuenta fue creada correctamente.\n"
                + ("TUTOR".equals(tipo)
                    ? "Tu registro está pendiente de aprobación."
                    : "Ya puedes iniciar sesión."),
                "Registro exitoso",
                JOptionPane.INFORMATION_MESSAGE
            );

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                this,
                resultado,
                "Error de registro",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void limpiarCampos() {

        txtUsername.setText("");
        txtEmail.setText("");
        txtPassword.setText("");
        txtNombre.setText("");
        txtApellidoPaterno.setText("");
        txtApellidoMaterno.setText("");

        if (txtGrupo != null) {
            txtGrupo.setText("");
        }

        if (txtSemestre != null) {
            txtSemestre.setText("");
        }

        if (txtEspecialidad != null) {
            txtEspecialidad.setText("");
        }

        if (txtTelefono != null) {
            txtTelefono.setText("");
        }
    }
}