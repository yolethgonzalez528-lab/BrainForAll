package vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;
import javax.swing.border.EmptyBorder;

import modelo.Sesion;

public class MenuPrincipalVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;

    public MenuPrincipalVista() {

        // VERIFICAR PERMISOS DE ADMINISTRADOR
        if (!Sesion.esAdmin()) {

            JOptionPane.showMessageDialog(
                    null,
                    "Acceso denegado. "
                    + "Esta sección es exclusiva para administradores."
            );

            dispose();
            return;
        }

        // CONFIGURACIÓN DE VENTANA
        setTitle("Brain For All - Menú de administrador");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 800, 850);
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBorder(new EmptyBorder(15, 15, 15, 15));
        setContentPane(contentPane);

        JPanel panelBotones = new JPanel(
                new GridLayout(0, 2, 15, 15)
        );

        // MÓDULO USUARIO
        JButton btnRegistrarUsuario = new JButton("Registrar usuario");
        JButton btnConsultarUsuarios = new JButton("Consultar usuarios");
        JButton btnActualizarUsuario = new JButton("Actualizar usuario");
        JButton btnEliminarUsuario = new JButton("Eliminar usuario");

        // MÓDULO ALUMNO
        JButton btnRegistrarAlumno = new JButton("Registrar alumno");
        JButton btnConsultarAlumnos = new JButton("Consultar alumnos");
        JButton btnActualizarAlumno = new JButton("Actualizar alumno");
        JButton btnEliminarAlumno = new JButton("Eliminar alumno");

        // MÓDULO TUTOR
        JButton btnRegistrarTutor = new JButton("Registrar maestro");
        JButton btnConsultarTutores = new JButton("Consultar maestros");
        JButton btnActualizarTutor = new JButton("Actualizar maestro");
        JButton btnEliminarTutor = new JButton("Eliminar maestro");

        // APROBACIÓN DE TUTORES
        JButton btnAprobarTutores = new JButton("Aprobar tutores");

        // MÓDULO MATERIA
        JButton btnRegistrarMateria = new JButton("Registrar materia");
        JButton btnConsultarMaterias = new JButton("Consultar materias");
        JButton btnActualizarMateria = new JButton("Actualizar materia");
        JButton btnEliminarMateria = new JButton("Eliminar materia");

        // MÓDULO TUTOR MATERIA
        JButton btnAsignarMateria = new JButton("Asignar materia a maestro");
        JButton btnConsultarAsignaciones = new JButton("Consultar asignaciones");
        JButton btnActualizarAsignacion = new JButton("Actualizar asignación");
        JButton btnEliminarAsignacion = new JButton("Eliminar asignación");

        // MÓDULO ALUMNO MATERIA
        JButton btnAsignarMateriaAlumno =
                new JButton("Asignar materias a alumnos");

        // MÓDULO RESPONSABLE
        JButton btnRegistrarResponsable = new JButton("Registrar responsable");
        JButton btnConsultarResponsables = new JButton("Consultar responsables");
        JButton btnActualizarResponsable = new JButton("Actualizar responsable");
        JButton btnEliminarResponsable = new JButton("Eliminar responsable");

        // NUEVA VINCULACIÓN RESPONSABLE-ALUMNO
        JButton btnVincularResponsable =
                new JButton("Vincular responsables con alumnos");

        // MÓDULO COSTO
        JButton btnRegistrarCosto = new JButton("Registrar costo");
        JButton btnConsultarCostos = new JButton("Consultar costos");
        JButton btnActualizarCosto = new JButton("Actualizar costo");
        JButton btnEliminarCosto = new JButton("Eliminar costo");

        // MÓDULO SOLICITUD DE ASESORÍA
        JButton btnRegistrarSolicitud = new JButton("Registrar solicitud");
        JButton btnConsultarSolicitudes = new JButton("Consultar solicitudes");
        JButton btnActualizarSolicitud = new JButton("Actualizar solicitud");
        JButton btnEliminarSolicitud = new JButton("Eliminar solicitud");

        // MÓDULO ADMINISTRADORES
        JButton btnCrearAdministrador = new JButton("Crear administrador");

        // CERRAR SESIÓN
        JButton btnCerrarSesion = new JButton("Cerrar sesión");

        // AGREGAR BOTONES AL PANEL

        // USUARIO
        panelBotones.add(btnRegistrarUsuario);
        panelBotones.add(btnConsultarUsuarios);
        panelBotones.add(btnActualizarUsuario);
        panelBotones.add(btnEliminarUsuario);

        // ALUMNO
        panelBotones.add(btnRegistrarAlumno);
        panelBotones.add(btnConsultarAlumnos);
        panelBotones.add(btnActualizarAlumno);
        panelBotones.add(btnEliminarAlumno);

        // TUTOR
        panelBotones.add(btnRegistrarTutor);
        panelBotones.add(btnConsultarTutores);
        panelBotones.add(btnActualizarTutor);
        panelBotones.add(btnEliminarTutor);

        // APROBACIÓN
        panelBotones.add(btnAprobarTutores);

        // MATERIA
        panelBotones.add(btnRegistrarMateria);
        panelBotones.add(btnConsultarMaterias);
        panelBotones.add(btnActualizarMateria);
        panelBotones.add(btnEliminarMateria);

        // TUTOR MATERIA
        panelBotones.add(btnAsignarMateria);
        panelBotones.add(btnConsultarAsignaciones);
        panelBotones.add(btnActualizarAsignacion);
        panelBotones.add(btnEliminarAsignacion);

        // ALUMNO MATERIA
        panelBotones.add(btnAsignarMateriaAlumno);

        // RESPONSABLE
        panelBotones.add(btnRegistrarResponsable);
        panelBotones.add(btnConsultarResponsables);
        panelBotones.add(btnActualizarResponsable);
        panelBotones.add(btnEliminarResponsable);

        // VINCULAR RESPONSABLE
        panelBotones.add(btnVincularResponsable);

        // COSTO
        panelBotones.add(btnRegistrarCosto);
        panelBotones.add(btnConsultarCostos);
        panelBotones.add(btnActualizarCosto);
        panelBotones.add(btnEliminarCosto);

        // SOLICITUD DE ASESORÍA
        panelBotones.add(btnRegistrarSolicitud);
        panelBotones.add(btnConsultarSolicitudes);
        panelBotones.add(btnActualizarSolicitud);
        panelBotones.add(btnEliminarSolicitud);

        // ADMINISTRADORES
        panelBotones.add(btnCrearAdministrador);

        // CERRAR SESIÓN
        panelBotones.add(btnCerrarSesion);

        contentPane.add(
                new JScrollPane(panelBotones),
                BorderLayout.CENTER
        );

        // EVENTOS USUARIO
        btnRegistrarUsuario.addActionListener(e ->
                new UsuarioVista().setVisible(true)
        );

        btnConsultarUsuarios.addActionListener(e ->
                new ConsultarUsuariosVista().setVisible(true)
        );

        btnActualizarUsuario.addActionListener(e ->
                new ActualizarUsuarioVista().setVisible(true)
        );

        btnEliminarUsuario.addActionListener(e ->
                new EliminarUsuarioVista().setVisible(true)
        );

        // EVENTOS ALUMNO
        btnRegistrarAlumno.addActionListener(e ->
                new AlumnoVista().setVisible(true)
        );

        btnConsultarAlumnos.addActionListener(e ->
                new ConsultarAlumnosVista().setVisible(true)
        );

        btnActualizarAlumno.addActionListener(e ->
                new ActualizarAlumnoVista().setVisible(true)
        );

        btnEliminarAlumno.addActionListener(e ->
                new EliminarAlumnoVista().setVisible(true)
        );

        // EVENTOS TUTOR
        btnRegistrarTutor.addActionListener(e ->
                new TutorVista().setVisible(true)
        );

        btnConsultarTutores.addActionListener(e ->
                new ConsultarTutoresVista().setVisible(true)
        );

        btnActualizarTutor.addActionListener(e ->
                new ActualizarTutorVista().setVisible(true)
        );

        btnEliminarTutor.addActionListener(e ->
                new EliminarTutorVista().setVisible(true)
        );

        // EVENTO APROBAR TUTORES
        btnAprobarTutores.addActionListener(e ->
                new TutorAprobacionVista().setVisible(true)
        );

        // EVENTOS MATERIA
        btnRegistrarMateria.addActionListener(e ->
                new MateriaVista().setVisible(true)
        );

        btnConsultarMaterias.addActionListener(e ->
                new ConsultarMateriasVista().setVisible(true)
        );

        btnActualizarMateria.addActionListener(e ->
                new ActualizarMateriaVista().setVisible(true)
        );

        btnEliminarMateria.addActionListener(e ->
                new EliminarMateriaVista().setVisible(true)
        );

        // EVENTOS TUTOR MATERIA
        btnAsignarMateria.addActionListener(e ->
                new TutorMateriaVista().setVisible(true)
        );

        btnConsultarAsignaciones.addActionListener(e ->
                new ConsultarTutorMateriasVista().setVisible(true)
        );

        btnActualizarAsignacion.addActionListener(e ->
                new ActualizarTutorMateriaVista().setVisible(true)
        );

        btnEliminarAsignacion.addActionListener(e ->
                new EliminarTutorMateriaVista().setVisible(true)
        );

        // EVENTO ASIGNAR MATERIAS A ALUMNOS
        btnAsignarMateriaAlumno.addActionListener(e ->
                new AsignarMateriaAlumnoVista().setVisible(true)
        );

        // EVENTOS RESPONSABLE
        btnRegistrarResponsable.addActionListener(e ->
                new ResponsableVista().setVisible(true)
        );

        btnConsultarResponsables.addActionListener(e ->
                new ConsultarResponsablesVista().setVisible(true)
        );

        btnActualizarResponsable.addActionListener(e ->
                new ActualizarResponsableVista().setVisible(true)
        );

        btnEliminarResponsable.addActionListener(e ->
                new EliminarResponsableVista().setVisible(true)
        );

        // EVENTO VINCULAR RESPONSABLE CON ALUMNO
        btnVincularResponsable.addActionListener(e ->
                new VincularResponsableVista().setVisible(true)
        );

        // EVENTOS COSTO
        btnRegistrarCosto.addActionListener(e ->
                new CostoVista().setVisible(true)
        );

        btnConsultarCostos.addActionListener(e ->
                new ConsultarCostosVista().setVisible(true)
        );

        btnActualizarCosto.addActionListener(e ->
                new ActualizarCostoVista().setVisible(true)
        );

        btnEliminarCosto.addActionListener(e ->
                new EliminarCostoVista().setVisible(true)
        );

        // EVENTOS SOLICITUD DE ASESORÍA
        btnRegistrarSolicitud.addActionListener(e ->
                new SolicitudAsesoriaVista().setVisible(true)
        );

        btnConsultarSolicitudes.addActionListener(e ->
                new ConsultarSolicitudesVista().setVisible(true)
        );

        btnActualizarSolicitud.addActionListener(e ->
                new ActualizarSolicitudVista().setVisible(true)
        );

        btnEliminarSolicitud.addActionListener(e ->
                new EliminarSolicitudVista().setVisible(true)
        );

        // CREAR ADMINISTRADOR
        btnCrearAdministrador.addActionListener(e -> {

            CrearAdministradorVista ventana =
                    new CrearAdministradorVista();

            ventana.setVisible(true);
        });

        // CERRAR SESIÓN
        btnCerrarSesion.addActionListener(e -> {

            Sesion.cerrar();

            LoginVista login = new LoginVista();
            login.setVisible(true);

            dispose();
        });
    }
}