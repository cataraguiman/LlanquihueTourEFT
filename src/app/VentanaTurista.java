package app;
import data.GestorPersona;
import model.Turista;
import javax.swing.*;
import java.awt.*;

// Se crea clase para la pantalla y la opción "Agregar Turista".
public class VentanaTurista extends JFrame {

    private JTextField txtNombre;
    private JTextField txtRut;
    private JTextField txtCelular;
    private JTextField txtIdioma;
    private JTextField txtEmail;

    private JButton btnGuardar;
    private JButton btnCancelar;

    private GestorPersona gestorPersona;



    public VentanaTurista(GestorPersona gestorPersona) {

        setTitle("Registrar Turista");
        setSize(450,350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(6, 2, 10, 10));

        // Campos de texto
        txtNombre = new JTextField();
        txtRut = new JTextField();
        txtCelular = new JTextField();
        txtIdioma = new JTextField();
        txtEmail = new JTextField();

        // Botones
        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");

        // Etiquetas y campos
        add(new JLabel("Nombre:"));
        add(txtNombre);

        add(new JLabel("Rut:"));
        add(txtRut);

        add(new JLabel("Celular:"));
        add(txtCelular);

        add(new JLabel("Idioma:"));
        add(txtIdioma);

        add(new JLabel("Email:"));
        add(txtEmail);

        add(btnGuardar);
        add(btnCancelar);

        // Eventos de los botones (interactuar).
        btnGuardar.addActionListener(e -> guardarTurista(gestorPersona));

        btnCancelar.addActionListener(e -> dispose());
    }

    // Registra un turista.
    private void guardarTurista(GestorPersona gestorPersona) {

        String nombre = txtNombre.getText();
        String rut = txtRut.getText();
        String celular = txtCelular.getText();
        String idioma = txtIdioma.getText();
        String email = txtEmail.getText();

        // Verifica que todos los datos hayan sido completados.
        if (nombre.trim().isEmpty() ||
                rut.trim().isEmpty() ||
                celular.trim().isEmpty() ||
                idioma.trim().isEmpty() ||
                email.trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debe completar todos los datos solicitados.",
                    "Datos incompletos",
                    JOptionPane.WARNING_MESSAGE);

            return;
        } else  {

            if (!rut.matches("^(\\d{1,2}\\.\\d{3}\\.\\d{3}|\\d{7,8})-[\\dkK]$")) {

                JOptionPane.showMessageDialog(
                        this,
                        "Ingrese un RUT válido (ej.: 12.345.678-9 o 12345678-9).",
                        "RUT inválido",
                        JOptionPane.ERROR_MESSAGE);

                return;
            }

            if (!celular.matches("\\d+")) {

                JOptionPane.showMessageDialog(
                        this,
                        "El número de celular debe contener solo números.",
                        "Celular inválido",
                        JOptionPane.ERROR_MESSAGE);

                return;
            }





            // Se instancia clase turista.
            Turista turista = new Turista(nombre, rut, celular, idioma, email);
            gestorPersona.registrarRecurso(turista);
            gestorPersona.guardarTuristaTXT(turista);





            JOptionPane.showMessageDialog(this,
                    "Turista registrado correctamente.\n\n"
                            + "Nombre: " + nombre
                            + "\nRut: " + rut
                            + "\nCelular: " + celular
                            + "\nIdioma: " + idioma
                            + "\nEmail: " + email);

            dispose();
        }
    }




}