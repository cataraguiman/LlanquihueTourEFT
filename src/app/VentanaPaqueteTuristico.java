package app;
import data.GestorPersona;
import model.PaqueteTuristico;
import model.Turista;
import javax.swing.*;
import java.awt.*;

// Se crea clase para la pantalla y la opción "Paquete Turístico".
public class VentanaPaqueteTuristico extends JFrame {


    private JTextField txtNombre;
    private JTextField txtTipoTour;
    private JTextField txtPrecio;

    private JButton btnGuardar;
    private JButton btnCancelar;

    private GestorPersona gestorPersona;



    public VentanaPaqueteTuristico(GestorPersona gestorPersona) {

        this.gestorPersona = gestorPersona;

        setTitle("Registrar Paquete Turístico");
        setSize(450,350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(6, 2, 10, 10));

        // Campos de texto.
        txtNombre= new JTextField();
        txtTipoTour= new JTextField();
        txtPrecio= new JTextField();

        // Botones.
        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");

        // Etiquetas y datos.

        add(new JLabel("Nombre"));
        add(txtNombre);

        add(new JLabel("Tipo tour:"));
        add(txtTipoTour);

        add(new JLabel("Precio:"));
        add(txtPrecio);

        add(btnGuardar);
        add(btnCancelar);

        // Eventos de los botones (interactuar).
        btnGuardar.addActionListener(e -> guardarPaqueteTuristico(gestorPersona));

        btnCancelar.addActionListener(e -> dispose());
    }

    // Registra un paquete turístico.
    private void guardarPaqueteTuristico(GestorPersona gestorPersona) {


        String nombre = txtNombre.getText();
        String tipoTour = txtTipoTour.getText();
        String precioTexto = txtPrecio.getText();

        // Verifica que todos los datos hayan sido completados.
        if (nombre.trim().isEmpty() ||
                tipoTour.trim().isEmpty() ||
                precioTexto.trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Debe completar todos los datos solicitados.",
                    "Datos incompletos",
                    JOptionPane.WARNING_MESSAGE);

            return;

        } else  {

            double precio;

            try {

                // Convierte el texto ingresado en el campo de precio al tipo de dato double.
                precio = Double.parseDouble(precioTexto);

                if (precio <= 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "El precio debe ser mayor que 0.",
                            "Dato inválido",
                            JOptionPane.ERROR_MESSAGE);

                    return;
                }

                // Se instancia clase paquete turistico.
                PaqueteTuristico paqueteTuristico = new PaqueteTuristico(nombre, tipoTour, precio);

                // Validación de datos (DUPLICADOS).
                if (gestorPersona.existePaquete(paqueteTuristico)) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Ya existe un paquete turístico con ese nombre.",
                            "Dato duplicado",
                            JOptionPane.WARNING_MESSAGE);

                    return;
                }

                gestorPersona.registrarRecurso(paqueteTuristico);
                gestorPersona.guardarPaqueteTuristicoTXT(paqueteTuristico);

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                        this,
                        "El precio debe contener solo números.",
                        "Dato inválido",
                        JOptionPane.ERROR_MESSAGE);

                return;
            }


            JOptionPane.showMessageDialog(this,
                    "Turista registrado correctamente.\n\n"
                            + "Nombre: " + nombre
                            + "\nTipoTour: " + tipoTour
                            + "\nPrecio: " + precio
            );

            dispose();
        }
    }





}
