package app;
import data.GestorPersona;
import model.ProveedorTuristico;
import model.Turista;
import javax.swing.*;
import java.awt.*;

// Se crea clase para la pantalla y la opción "Agregar Proveedor Turístico".
public class VentanaProveedorTuristico extends JFrame {

    private JTextField txtNombre;
    private JTextField txtRut;
    private JTextField txtCelular;
    private JTextField txtEmpresa;
    private JTextField txtTipoServicio;

    private JButton btnGuardar;
    private JButton btnCancelar;

    private GestorPersona gestorPersona;



    public VentanaProveedorTuristico(GestorPersona gestorPersona) {

        setTitle("Registrar Proveedor Turístico");
        setSize(450,350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(6, 2, 10, 10));

        // Campos de texto
        txtNombre = new JTextField();
        txtRut = new JTextField();
        txtCelular = new JTextField();
        txtEmpresa = new JTextField();
        txtTipoServicio = new JTextField();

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

        add(new JLabel("Empresa:"));
        add(txtEmpresa);

        add(new JLabel("Tipo Servicio:"));
        add(txtTipoServicio);

        add(btnGuardar);
        add(btnCancelar);

        // Eventos de los botones (interactuar).
        btnGuardar.addActionListener(e -> guardarProveedorTuristico(gestorPersona));

        btnCancelar.addActionListener(e -> dispose());
    }

    // Registra un proveedor turístico.
    private void guardarProveedorTuristico(GestorPersona gestorPersona) {

        String nombre = txtNombre.getText();
        String rut = txtRut.getText();
        String celular = txtCelular.getText();
        String empresa = txtEmpresa.getText();
        String tipoServicio = txtTipoServicio.getText();

        // Verifica que todos los datos hayan sido completados.
        if (nombre.trim().isEmpty() ||
                rut.trim().isEmpty() ||
                celular.trim().isEmpty() ||
                empresa.trim().isEmpty() ||
                tipoServicio.trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debe completar todos los datos solicitados.",
                    "Datos incompletos",
                    JOptionPane.WARNING_MESSAGE);

            return;
        } else  {

            // Se instancia clase guia turístico.
            ProveedorTuristico proveedorTuristico = new ProveedorTuristico(nombre, rut, celular, empresa, tipoServicio);
            gestorPersona.registrarRecurso(proveedorTuristico);
            gestorPersona.guardarProveedorTuristicoTXT(proveedorTuristico);





            JOptionPane.showMessageDialog(this,
                    "Proveedor Turístico registrado correctamente.\n\n"
                            + "Nombre: " + nombre
                            + "\nRut: " + rut
                            + "\nCelular: " + celular
                            + "\nEmpresa: " + empresa
                            + "\nTipoServicio: " + tipoServicio);

            dispose();
        }
    }

}


