package vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;

import javax.swing.border.EmptyBorder;

import modelo.Sesion;
import modelo.Materia;

import controlador.TutorMateriaControlador;

public class MenuTutorVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;

    public MenuTutorVista() {

        if (!Sesion.haySesion() ||
            !"TUTOR".equals(Sesion.getRolActual())) {

            JOptionPane.showMessageDialog(
                null,
                "No tienes permisos para acceder a este panel."
            );

            dispose();
            return;
        }

        setTitle("Brain For All - Panel del tutor");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 800, 600);
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBorder(new EmptyBorder(20, 20, 20, 20));
        setContentPane(contentPane);

        JLabel titulo = new JLabel(
            "BIENVENIDO AL ESPACIO DEL TUTOR",
            SwingConstants.CENTER
        );

        contentPane.add(titulo, BorderLayout.NORTH);

        JPanel panelBotones = new JPanel(
            new GridLayout(0, 2, 15, 15)
        );

        JButton btnMateriales = new JButton("Publicar material");
        JButton btnMaterias = new JButton("Mis materias");
        JButton btnAsesorias = new JButton("Gestionar asesorías");
        JButton btnCerrarSesion = new JButton("Cerrar sesión");

        panelBotones.add(btnMateriales);
        panelBotones.add(btnMaterias);
        panelBotones.add(btnAsesorias);
        panelBotones.add(btnCerrarSesion);

        contentPane.add(
            new JScrollPane(panelBotones),
            BorderLayout.CENTER
        );

        // PUBLICAR MATERIAL
        btnMateriales.addActionListener(e -> {
            PublicarMaterialVista ventana =
                new PublicarMaterialVista();

            ventana.setVisible(true);
        });

        // CONSULTAR MATERIAS
        btnMaterias.addActionListener(e ->
            consultarMisMaterias()
        );

        // GESTIONAR ASESORÍAS
        btnAsesorias.addActionListener(e ->
            JOptionPane.showMessageDialog(
                this,
                "Aquí podrás gestionar las asesorías."
            )
        );

        // CERRAR SESIÓN
        btnCerrarSesion.addActionListener(e -> {
            Sesion.cerrar();

            LoginVista login = new LoginVista();
            login.setVisible(true);

            dispose();
        });
    }

    // CONSULTAR MATERIAS ASIGNADAS AL TUTOR
    private void consultarMisMaterias() {

        TutorMateriaControlador controlador =
            new TutorMateriaControlador();

        ArrayList<Materia> materias =
            controlador.consultarMateriasPorUsuario(
                Sesion.getIdUsuarioActual()
            );

        if (materias.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Todavía no tienes materias asignadas."
            );

            return;
        }

        StringBuilder mensaje = new StringBuilder();

        mensaje.append("TUS MATERIAS ASIGNADAS:\n\n");

        for (Materia materia : materias) {

            mensaje.append("• ")
                   .append(materia.getNombre())
                   .append("\n");
        }

        JOptionPane.showMessageDialog(
            this,
            mensaje.toString(),
            "Mis materias",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
}