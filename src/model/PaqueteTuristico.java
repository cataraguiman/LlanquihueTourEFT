package model;

// Subclase 4: se implementa interface.
public class PaqueteTuristico implements Registrable {
    protected String nombre;
    protected String tipoTour;
    protected double precio;

    // Constructor vacío.
    public PaqueteTuristico() {
    }

    // Constructor con atributos.
    public PaqueteTuristico(String nombre, String tipoTour, double precio) {
        this.nombre = nombre;
        this.tipoTour = tipoTour;
        this.precio = precio;
    }

    // Getter y Setter.
    public String getNombre() {
        return nombre;
    }

    public PaqueteTuristico setNombre(String nombre) {
        this.nombre = nombre;
        return this;
    }

    public String getTipoTour() {
        return tipoTour;
    }

    public PaqueteTuristico setTipoTour(String tipoTour) {
        this.tipoTour = tipoTour;
        return this;
    }

    public double getPrecio() {
        return precio;
    }

    public PaqueteTuristico setPrecio(double precio) {
        this.precio = precio;
        return this;
    }

    // Metodo implementado desde la interfaz Registrable que muestra un resumen del paquete turístico.
    @Override
    public void mostrarResumen() {
        System.out.println("|| Paquete Turístico || "
                + "Nombre: " + nombre
                + " | Tipo de tour: " + tipoTour
                + " | Precio: $" + precio);
    }

    // Retorna los valores para guardar en el archivo de texto.
    public String datosRegistrar() {
        return nombre + ";" + tipoTour + ";" + precio;
    }

    // Retorna el nombre del paquete turístico para mostrarlo en el JComboBox.
    @Override
    public String toString() {
        return nombre;
    }
}


