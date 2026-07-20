package app;
import data.GestorPersona;
import model.*;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

// Importaciones para utilizar un selector de fechas en la interfaz.
import javax.swing.JSpinner;
import javax.swing.SpinnerDateModel;

// Importaciones para manejar y dar formato a las fechas.
import java.util.Date;
import java.text.SimpleDateFormat;


// Se crea clase para la pantalla y la opción "Agregar Reserva".
public class VentanaReserva extends JFrame {

    // Selector de fecha para registrar la reserva.
    private JSpinner txtFechaReserva;
    private JTextField txtCantidadPersonas;
    private JComboBox<PaqueteTuristico> cmbPaquetes;

    private JButton btnGuardar;
    private JButton btnCancelar;

    private GestorPersona gestorPersona;



    public VentanaReserva(GestorPersona gestorPersona) {

        this.gestorPersona = gestorPersona;

        setTitle("Registrar Reserva");
        setSize(450,350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(6, 2, 10, 10));

        // Campos de texto
        txtFechaReserva = new JSpinner(new SpinnerDateModel());

        JSpinner.DateEditor editor =
                new JSpinner.DateEditor(txtFechaReserva, "dd/MM/yyyy");

        txtFechaReserva.setEditor(editor);
        txtCantidadPersonas = new JTextField();

        // Lista desplegable de paquetes turísticos
        cmbPaquetes = new JComboBox<>();

        // Se obtiene la lista de paquetes turísticos almacenados en el archivo de texto.
        ArrayList<PaqueteTuristico> listaPaquetes = gestorPersona.cargarPaquetesTXT();

        for (PaqueteTuristico paquete : listaPaquetes) {

            // Se agrega cada paquete turístico al JComboBox.
            cmbPaquetes.addItem(paquete);



        }



        // Botones
        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");

        // Etiquetas y campos
        add(new JLabel("Fecha Reserva:"));
        add(txtFechaReserva);

        add(new JLabel("Cantidad Personas:"));
        add(txtCantidadPersonas);

        add(new JLabel("Paquete turístico:"));
        add(cmbPaquetes);

        add(btnGuardar);
        add(btnCancelar);

        // Eventos de los botones (interactuar).
        btnGuardar.addActionListener(e -> guardarReserva(gestorPersona));

        btnCancelar.addActionListener(e -> dispose());

    }

    // Registra una Reserva.
    private void guardarReserva(GestorPersona gestorPersona) {

        Date fecha = (Date) txtFechaReserva.getValue();

        SimpleDateFormat formato =
                new SimpleDateFormat("dd/MM/yyyy");

        String fechaReserva = formato.format(fecha);
        String cantidadPersonas = txtCantidadPersonas.getText();

        PaqueteTuristico paqueteTuristico =
                (PaqueteTuristico) cmbPaquetes.getSelectedItem();

// Verifica que todos los datos hayan sido completados.
        if (fechaReserva.trim().isEmpty() ||
                cantidadPersonas.trim().isEmpty() ||
                paqueteTuristico == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debe completar todos los datos solicitados.",
                    "Datos incompletos",
                    JOptionPane.WARNING_MESSAGE);

            return;

        } else {

            int cantidad;

            try {

                cantidad = Integer.parseInt(cantidadPersonas);

                if (cantidad <= 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "La cantidad de personas debe ser mayor que 0.",
                            "Dato inválido",
                            JOptionPane.ERROR_MESSAGE);

                    return;
                }

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                        this,
                        "La cantidad de personas debe contener solo números.",
                        "Dato inválido",
                        JOptionPane.ERROR_MESSAGE);

                return;
            }













            // Se instancia la clase Reserva.
            Reserva reserva = new Reserva(
                    fechaReserva,
                    cantidadPersonas,
                    paqueteTuristico);

            gestorPersona.registrarRecurso(reserva);
            gestorPersona.guardarReservaTXT(reserva);

            JOptionPane.showMessageDialog(
                    this,
                    "Reserva registrada correctamente.\n\n"
                            + "Fecha de reserva: " + fechaReserva
                            + "\nCantidad de personas: " + cantidadPersonas
                            + "\nPaquete turístico: " + paqueteTuristico.getNombre());

            dispose();
        }
    }



}
