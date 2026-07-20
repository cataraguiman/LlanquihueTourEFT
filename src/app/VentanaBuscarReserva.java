package app;

import data.GestorPersona;
import model.Reserva;

import javax.swing.*;
import javax.swing.JSpinner;
import javax.swing.SpinnerDateModel;
// Importación para utilizar el modelo de datos de la tabla.
import javax.swing.table.DefaultTableModel;

// Importaciones para organizar la distribución de los componentes de la interfaz.
import java.awt.BorderLayout;
import java.awt.GridLayout;

// Importaciones para trabajar con listas y fechas.
import java.util.ArrayList;
import java.util.Date;
import java.text.SimpleDateFormat;


public class VentanaBuscarReserva extends JFrame {

    private GestorPersona gestorPersona;

    // Campos de búsqueda.

    // Selector de fecha para buscar reservas.
    private JSpinner txtBuscarFecha;
    private JTextField txtBuscarCantidad;
    private JTextField txtBuscarPaquete;

    // Tabla para mostrar las reservas registradas.
    private JTable tablaReservas;
    private JScrollPane scrollTabla;

    // Modelo de datos de la tabla.
    private DefaultTableModel modeloTabla;


    // Botones de la ventana.
    private JButton btnBuscar;
    private JButton btnMostrarTodo;
    private JButton btnCerrar;

    public VentanaBuscarReserva(GestorPersona gestorPersona) {

        this.gestorPersona = gestorPersona;

        setTitle("Buscar Reservas");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Se establece un diseño BorderLayout para organizar los componentes de la ventana.
        setLayout(new BorderLayout(10, 10));
        // Panel superior que contiene los filtros de búsqueda.
        JPanel panelBusqueda = new JPanel(new GridLayout(4, 2, 5, 5));

        // Se inicializan los campos de búsqueda.
        txtBuscarFecha = new JSpinner(new SpinnerDateModel());

        JSpinner.DateEditor editor =
                new JSpinner.DateEditor(txtBuscarFecha, "dd/MM/yyyy");

        txtBuscarFecha.setEditor(editor);
        txtBuscarCantidad = new JTextField();
        txtBuscarPaquete = new JTextField();


        // Se inicializan los botones de la ventana.
        btnBuscar = new JButton("Buscar");
        btnMostrarTodo = new JButton("Mostrar Todo");
        btnCerrar = new JButton("Cerrar");

        // Se agregan las etiquetas y los campos de búsqueda al panel.
        panelBusqueda.add(new JLabel("Fecha de reserva:"));
        panelBusqueda.add(txtBuscarFecha);

        panelBusqueda.add(new JLabel("Cantidad de personas:"));
        panelBusqueda.add(txtBuscarCantidad);

        panelBusqueda.add(new JLabel("Paquete turístico:"));
        panelBusqueda.add(txtBuscarPaquete);

        // Se agregan los botones al panel.
        panelBusqueda.add(btnBuscar);
        panelBusqueda.add(btnMostrarTodo);

        // Se agrega el panel de búsqueda en la parte superior de la ventana.
        add(panelBusqueda, BorderLayout.NORTH);

        // Se crea un modelo de tabla que impide la edición de las celdas.
        modeloTabla = new DefaultTableModel() {

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }

        };

        modeloTabla.addColumn("Fecha Reserva");
        modeloTabla.addColumn("Cantidad Personas");
        modeloTabla.addColumn("Paquete Turístico");

        // Se crea la tabla utilizando el modelo definido.
        tablaReservas = new JTable(modeloTabla);

        // Se agrega la tabla dentro de un JScrollPane.
        scrollTabla = new JScrollPane(tablaReservas);

        // Se agrega la tabla al centro de la ventana.
        add(scrollTabla, BorderLayout.CENTER);

        // Se cargan las reservas registradas en la tabla.
        cargarTablaReservas();

        // Se asigna el evento al botón Buscar.
        btnBuscar.addActionListener(e -> buscarReservas());

        // Se asigna el evento al botón Mostrar Todo.
        btnMostrarTodo.addActionListener(e -> mostrarTodasLasReservas());

    }

    private void cargarTablaReservas() {

        // Se obtienen todas las reservas registradas.
        ArrayList<Reserva> listaReservas = gestorPersona.cargarReservasTXT();

        // Se recorren todas las reservas cargadas.
        for (Reserva reserva : listaReservas) {

            // Se obtienen los datos de la reserva.
            String fecha = reserva.getFechaReserva();
            String cantidad = reserva.getCantidadPersonas();
            String paquete = reserva.getPaqueteTuristico().getNombre();

            // Se agrega la reserva como una nueva fila de la tabla.
            modeloTabla.addRow(new Object[]{
                    fecha,
                    cantidad,
                    paquete
            });

        }

    }


    // Realiza la búsqueda de reservas según los filtros ingresados.
    private void buscarReservas() {

        // Se eliminan las filas actuales de la tabla.
        modeloTabla.setRowCount(0);

        // Se obtienen los valores ingresados en los filtros de búsqueda.
        Date fechaSeleccionada = (Date) txtBuscarFecha.getValue();
        String cantidadBuscada = txtBuscarCantidad.getText().trim();
        String paqueteBuscado = txtBuscarPaquete.getText().trim();

        // Se convierte la fecha seleccionada al formato utilizado en las reservas.
        SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy");
        String fechaBuscada = formatoFecha.format(fechaSeleccionada);

        // Se cargan nuevamente todas las reservas registradas.
        ArrayList<Reserva> listaReservas = gestorPersona.cargarReservasTXT();


        // Se recorren todas las reservas para aplicar los filtros.
        for (Reserva reserva : listaReservas) {

            // Se obtienen los datos de la reserva.
            String fechaReserva = reserva.getFechaReserva();
            String cantidadReserva = reserva.getCantidadPersonas();
            String paqueteReserva = reserva.getPaqueteTuristico().getNombre();

            // Se verifica si la reserva cumple con cada filtro.
            boolean coincideFecha = fechaReserva.equals(fechaBuscada);
            boolean coincideCantidad = cantidadBuscada.isEmpty() || cantidadReserva.equals(cantidadBuscada);
            boolean coincidePaquete = paqueteBuscado.isEmpty() || paqueteReserva.trim().equalsIgnoreCase(paqueteBuscado.trim());

            // Si la reserva cumple con todos los filtros, se agrega a la tabla.
            if (coincideFecha && coincideCantidad && coincidePaquete) {

                modeloTabla.addRow(new Object[]{
                        fechaReserva,
                        cantidadReserva,
                        paqueteReserva
                });

            }



        }


    }

    // Muestra nuevamente todas las reservas registradas.
    private void mostrarTodasLasReservas() {

        // Se eliminan todas las filas de la tabla.
        modeloTabla.setRowCount(0);

        // Se limpian los campos de búsqueda.
        txtBuscarCantidad.setText("");
        txtBuscarPaquete.setText("");
        txtBuscarFecha.setValue(new Date());


        // Se cargan nuevamente todas las reservas registradas.
        cargarTablaReservas();

    }


}