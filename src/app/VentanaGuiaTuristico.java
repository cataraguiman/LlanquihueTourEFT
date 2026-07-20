package app;
import data.GestorPersona;
import model.GuiaTuristico;
import model.Turista;
import javax.swing.*;
import java.awt.*;

// Se crea clase para la pantalla y la opción "Agregar Guia Turístico".
public class VentanaGuiaTuristico extends JFrame {

    private JTextField txtNombre;
    private JTextField txtRut;
    private JTextField txtCelular;
    private JTextField txtEspecialidad;
    private JTextField txtExperiencia;

    private JButton btnGuardar;
    private JButton btnCancelar;

    private GestorPersona gestorPersona;

    public VentanaGuiaTuristico(GestorPersona gestorPersona) {

        setTitle("Registrar Turista");
        setSize(450,350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(6, 2, 10, 10));

        // Campos de texto.
        txtNombre = new JTextField();
        txtRut = new JTextField();
        txtCelular = new JTextField();
        txtEspecialidad = new JTextField();
        txtExperiencia = new JTextField();

        // Botones.
        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");

        // Etiquetas y atributos.
        add(new JLabel("Nombre:"));
        add(txtNombre);

        add(new JLabel("Rut:"));
        add(txtRut);

        add(new JLabel("Celular:"));
        add(txtCelular);

        add(new JLabel("Especialidad:"));
        add(txtEspecialidad);

        add(new JLabel("Experiencia:"));
        add(txtExperiencia);

        add(btnGuardar);
        add(btnCancelar);

        // Eventos de los botones (interactuar).
        btnGuardar.addActionListener(e -> guardarGuiaTuristico(gestorPersona));

        btnCancelar.addActionListener(e -> dispose());
    }

    // Registra un Guia Turístico.
    private void guardarGuiaTuristico(GestorPersona gestorPersona) {

        String nombre = txtNombre.getText();
        String rut = txtRut.getText();
        String celular = txtCelular.getText();
        String especialidad = txtEspecialidad.getText();
        String experiencia = txtExperiencia.getText();

        // Verifica que todos los datos hayan sido completados.
        if (nombre.trim().isEmpty() ||
                rut.trim().isEmpty() ||
                celular.trim().isEmpty() ||
                especialidad.trim().isEmpty() ||
                experiencia.trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debe completar todos los datos solicitados.",
                    "Datos incompletos",
                    JOptionPane.WARNING_MESSAGE);

            return;
        } else  {

            // Se instancia clase GuiaTuristico.
            GuiaTuristico guiaturistico = new GuiaTuristico(nombre, rut, celular, especialidad, experiencia);
            gestorPersona.registrarRecurso(guiaturistico);
            gestorPersona.guardarGuiaTuristicoTXT(guiaturistico);


            JOptionPane.showMessageDialog(this,
                    "Turista registrado correctamente.\n\n"
                            + "Nombre: " + nombre
                            + "\nRut: " + rut
                            + "\nCelular: " + celular
                            + "\nEspecialidad: " + especialidad
                            + "\nExperiencia: " + experiencia);

            dispose();
        }
    }
}
