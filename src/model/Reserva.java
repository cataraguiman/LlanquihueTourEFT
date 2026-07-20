package model;
// Subclase 5: se implementa interface.
public class Reserva implements Registrable {

    protected String fechaReserva;
    protected String cantidadPersonas;
    protected PaqueteTuristico paqueteTuristico;

    // Constuctor vacío.
    public Reserva() {
    }

    // Constructor con atributos.

    public Reserva(String fechaReserva, String cantidadPersonas, PaqueteTuristico paqueteTuristico) {
        this.fechaReserva = fechaReserva;
        this.cantidadPersonas = cantidadPersonas;
        this.paqueteTuristico = paqueteTuristico;
    }


    // Getter y Setter.

    public String getFechaReserva() {
        return fechaReserva;
    }

    public Reserva setFechaReserva(String fechaReserva) {
        this.fechaReserva = fechaReserva;
        return this;
    }

    public String getCantidadPersonas() {
        return cantidadPersonas;
    }

    public Reserva setCantidadPersonas(String cantidadPersonas) {
        this.cantidadPersonas = cantidadPersonas;
        return this;
    }

    public PaqueteTuristico getPaqueteTuristico() {
        return paqueteTuristico;
    }

    public Reserva setPaqueteTuristico(PaqueteTuristico paqueteTuristico) {
        this.paqueteTuristico = paqueteTuristico;
        return this;
    }

    // Método implementado desde la interfaz Registrable que muestra un resumen de la reserva.
    @Override
    public void mostrarResumen() {
        System.out.println("|| Reserva || "
                + "Fecha: " + fechaReserva
                + " | Cantidad de personas: " + cantidadPersonas
                + " | Paquete turístico: " + paqueteTuristico.getNombre());
    }

    // Retorna los valores para guardar en el archivo de texto.
    public String datosRegistrar() {
        return fechaReserva + ";" + cantidadPersonas + ";" + paqueteTuristico.getNombre();
    }

}
