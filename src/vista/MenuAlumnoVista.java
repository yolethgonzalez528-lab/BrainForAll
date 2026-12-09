package vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Desktop;
import java.net.URI;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.DefaultListModel;
import javax.swing.JList;

import modelo.Sesion;
import modelo.Materia;
import modelo.Material;

import controlador.AlumnoMateriaControlador;
import controlador.MaterialControlador;

public class MenuAlumnoVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;

    public MenuAlumnoVista() {

        if (!Sesion.haySesion() ||
            !"ALUMNO".equals(Sesion.getRolActual())) {

            JOptionPane.showMessageDialog(
                null,
                "No tienes permisos para acceder a este panel."
            );

            dispose();
            return;
        }

        setTitle("Brain For All - Panel del alumno");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 800, 600);
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBorder(new EmptyBorder(20, 20, 20, 20));
        setContentPane(contentPane);

        JLabel titulo = new JLabel(
            "BIENVENIDO AL ESPACIO DEL ALUMNO",
            SwingConstants.CENTER
        );

        contentPane.add(titulo, BorderLayout.NORTH);

        JPanel panelBotones = new JPanel(
            new GridLayout(0, 2, 15, 15)
        );

        JButton btnMaterias = new JButton("Mis materias");
        JButton btnMateriales = new JButton("Material de estudio");
        JButton btnAsesorias = new JButton("Solicitar asesoría");
        JButton btnSeguimiento = new JButton("Mi seguimiento");
        JButton btnCerrarSesion = new JButton("Cerrar sesión");

        panelBotones.add(btnMaterias);
        panelBotones.add(btnMateriales);
        panelBotones.add(btnAsesorias);
        panelBotones.add(btnSeguimiento);
        panelBotones.add(btnCerrarSesion);

        contentPane.add(
            new JScrollPane(panelBotones),
            BorderLayout.CENTER
        );

        btnMaterias.addActionListener(e -> consultarMisMaterias());

        btnMateriales.addActionListener(e -> consultarMateriales());

        btnAsesorias.addActionListener(e -> {
            SolicitudAsesoriaVista ventana =
                new SolicitudAsesoriaVista();

            ventana.setVisible(true);
        });

        btnSeguimiento.addActionListener(e ->
            JOptionPane.showMessageDialog(
                this,
                "Aquí podrás consultar tu seguimiento académico."
            )
        );

        btnCerrarSesion.addActionListener(e -> {
            Sesion.cerrar();

            LoginVista login = new LoginVista();
            login.setVisible(true);

            dispose();
        });
    }

    // CONSULTAR MATERIAS DEL ALUMNO
    private void consultarMisMaterias() {

        AlumnoMateriaControlador controlador =
            new AlumnoMateriaControlador();

        ArrayList<Materia> materias =
            controlador.consultarMateriasAlumno(
                Sesion.getIdUsuarioActual()
            );

        if (materias.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Todavía no tienes materias asignadas."
            );

            return;
        }

        DefaultListModel<String> modeloLista =
            new DefaultListModel<>();

        for (Materia materia : materias) {
            modeloLista.addElement(materia.getNombre());
        }

        JList<String> lista = new JList<>(modeloLista);

        JScrollPane scroll = new JScrollPane(lista);
        scroll.setPreferredSize(new java.awt.Dimension(300, 200));

        JOptionPane.showMessageDialog(
            this,
            scroll,
            "Mis materias",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    // CONSULTAR MATERIAL DE ESTUDIO
    private void consultarMateriales() {

        AlumnoMateriaControlador controladorMaterias =
            new AlumnoMateriaControlador();

        MaterialControlador controladorMateriales =
            new MaterialControlador();

        ArrayList<Materia> materias =
            controladorMaterias.consultarMateriasAlumno(
                Sesion.getIdUsuarioActual()
            );

        if (materias.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "No tienes materias asignadas."
            );

            return;
        }

        DefaultListModel<String> modeloLista =
            new DefaultListModel<>();

        ArrayList<Material> listaMateriales =
            new ArrayList<>();

        for (Materia materia : materias) {

            ArrayList<Material> materiales =
                controladorMateriales.consultarMaterialesPorMateria(
                    materia.getId_materia()
                );

            for (Material material : materiales) {

                modeloLista.addElement(
                    materia.getNombre() + " | "
                    + material.getTitulo() + " | "
                    + material.getTipo_material()
                );

                listaMateriales.add(material);
            }
        }

        if (modeloLista.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Todavía no hay materiales publicados para tus materias."
            );

            return;
        }

        JList<String> lista = new JList<>(modeloLista);

        lista.setSelectionMode(
            javax.swing.ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scroll = new JScrollPane(lista);
        scroll.setPreferredSize(
            new java.awt.Dimension(500, 250)
        );

        Object[] opciones = {
            "Abrir material",
            "Cancelar"
        };

        int resultado = JOptionPane.showOptionDialog(
            this,
            scroll,
            "Material de estudio",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.INFORMATION_MESSAGE,
            null,
            opciones,
            opciones[0]
        );

        if (resultado == 0) {

            int indice = lista.getSelectedIndex();

            if (indice == -1) {

                JOptionPane.showMessageDialog(
                    this,
                    "Primero selecciona un material."
                );

                return;
            }

            Material materialSeleccionado =
                listaMateriales.get(indice);

            abrirMaterial(materialSeleccionado);
        }
    }

    // ABRIR MATERIAL EN EL NAVEGADOR
    private void abrirMaterial(Material material) {

        try {

            String url = material.getUrl_archivo();

            if (url == null || url.trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Este material no tiene un enlace disponible."
                );

                return;
            }

            url = url.trim();

            if (!url.startsWith("https://") &&
                !url.startsWith("http://")) {

                JOptionPane.showMessageDialog(
                    this,
                    "El enlace del material no es válido."
                );

                return;
            }

            if (!Desktop.isDesktopSupported() ||
                !Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {

                JOptionPane.showMessageDialog(
                    this,
                    "No se puede abrir el navegador desde este equipo."
                );

                return;
            }

            Desktop.getDesktop().browse(new URI(url));

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "No se pudo abrir el material.\n"
                + "Verifica que el enlace de Google Drive sea correcto."
            );

            e.printStackTrace();
        }
    }
}