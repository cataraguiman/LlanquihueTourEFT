package app;

// Importación de clases y librerías necesarias para el funcionamiento del sistema.
import data.GestorPersona;
import data.GestorReservas;
import model.*;
import javax.swing.*; // Librería Swing.
import java.awt.Dimension;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.FileReader;
import java.util.ArrayList;

public class Main extends JFrame {
    public static void main(String[] args) {
        Main m = new Main();
    }

    // Se instancia el gestor encargado de administrar las reservas.
    GestorPersona gestorPersona = new GestorPersona();

    // Ventana principal.

    public Main () {


        // 1. CONFIGURACIÓN DE LA VENTANA.

        setTitle(" || Sistema de Gestión de Reservas Turísticas || "); // Metodo que establece el texto que aparcerá en la barra de título de tu ventana.
        setSize(550, 350); // Define el ancho y alto de tu ventana en pixeles. (ej: 400 de ancho y 250 de alto).
        setLocationRelativeTo(null); // Centra la ventana en la pantalla del usuario. Al pasar null, se centra en la pantalla.
        setDefaultCloseOperation(EXIT_ON_CLOSE); // Muy importante para que tu aplicación cierre correctamente. Indica que cuando el usuario haga clic en el boton de cerrar de la ventana "X", la aplicación terminará su ejecución.

        setVisible(true);

        // 2. CREACIÓN DEL PANEL.
        // crea un nuevo panel que actuará como contenedor para agrupar los botones.
        JPanel panel = new JPanel();



        // 3. CREACIÓN DE BOTONES.
        // Agregar contenido al panel. (ya sea botones, cuadros de texto, etc.).
        // Crea un botón nuevo. btnOpcion1, btnOpcion2
        // JButton es un tipo de objeto
        // JButton tiene métodos particulares

        JButton btnRegistrarTurista = new JButton("1) Registrar Turista");
        JButton btnRegistrarGuiaTuristico = new JButton("2) Registrar Guía Turístico");
        JButton btnRegistarProveedorTuristico = new JButton("3) Registrar Proveedor Turístico");
        JButton btnRegistrarPaqueteTuristico = new JButton("4) Registrar Paquete Turistico");
        JButton btnRegistrarReserva = new JButton("5) Registrar Reserva");
        JButton btnBuscarReservas = new JButton("6) Buscar Reservas");
        JButton btnSalir = new JButton("7) Salir");

        btnRegistrarTurista.setPreferredSize(new Dimension(300, 25));
        btnRegistrarGuiaTuristico.setPreferredSize(new Dimension(300, 25));
        btnRegistarProveedorTuristico.setPreferredSize(new Dimension(300, 25));
        btnRegistrarPaqueteTuristico.setPreferredSize(new Dimension(300, 25));
        btnRegistrarReserva.setPreferredSize(new Dimension(300, 25));
        btnBuscarReservas.setPreferredSize(new Dimension(300, 25));
        btnSalir.setPreferredSize(new Dimension(300, 25));


        // 4. AGREAGAR ACCIONES AL BOTÓN (EVENTO).
        // addActionListener : es un metodo para agregar acción a un botón (EJ: LLAMADO A UN METODO).
        // e --> Cuando el usuario hace clic en el botón, se ejecuta el metodo registrarPrestamo
        // Se instancia la ventana turista y se hace visible.
        btnRegistrarTurista.addActionListener(e -> new VentanaTurista(gestorPersona).setVisible(true));
        btnRegistrarGuiaTuristico.addActionListener(e -> new VentanaGuiaTuristico(gestorPersona).setVisible(true));
        btnRegistarProveedorTuristico.addActionListener(e -> new VentanaProveedorTuristico(gestorPersona).setVisible(true));
        btnRegistrarPaqueteTuristico.addActionListener(e -> new VentanaPaqueteTuristico(gestorPersona).setVisible(true));
        btnRegistrarReserva.addActionListener(e -> new VentanaReserva(gestorPersona).setVisible(true));
        btnBuscarReservas.addActionListener(e -> new VentanaBuscarReserva(gestorPersona).setVisible(true));
        btnSalir.addActionListener(e -> salir());


        // 5. AGREGAR BOTONES AL PANEL.
        // A un panel declarado "panel", con metodo: .add(COMPONENTE); se agrega al panel.
        panel.add(btnRegistrarTurista);
        panel.add(btnRegistrarGuiaTuristico);    
        panel.add(btnRegistarProveedorTuristico);
        panel.add(btnRegistrarPaqueteTuristico);
        panel.add(btnRegistrarReserva);
        panel.add(btnBuscarReservas);
        panel.add(btnSalir);

        // 6. AGREGAR EL PANEL A LA VENTANA.
        add(panel);
    }

    // SE CREA EL MÉTODO "SALIR".
    public void salir() {
        JOptionPane.showMessageDialog(this, "Cerrando sistema...");
        System.exit(0);
    }
}
