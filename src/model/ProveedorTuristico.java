package model;
// Subclase 3: hereda o extiende de la clase Persona.
// Se implementa la interface.

public class ProveedorTuristico extends Persona  implements Registrable {
    protected String empresa;
    protected String tipoServicio;

    // Constructor vacío.
    public ProveedorTuristico() {
    }

    // Constructor con atributos.
    public ProveedorTuristico(String empresa, String tipoServicio) {
        this.empresa = empresa;
        this.tipoServicio = tipoServicio;
    }

    public ProveedorTuristico(String nombre, String rut, String celular, String empresa, String tipoServicio) {
        super(nombre, rut, celular);
        this.empresa = empresa;
        this.tipoServicio = tipoServicio;
    }

    // Getter y Setter.

    public String getTipoServicio() {
        return tipoServicio;
    }

    public ProveedorTuristico setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
        return this;
    }

    public String getEmpresa() {
        return empresa;
    }

    public ProveedorTuristico setEmpresa(String empresa) {
        this.empresa = empresa;
        return this;
    }

    // Metodo toString que muestra un resumen de la información del proveedor turístico.
    // Implementación del metodo definido en la interfaz Registrable.
    @Override
    public void mostrarResumen() {
        System.out.println("|| Proveedor Turístico || "
                + "Nombre: " + nombre
                + " | Rut: " + rut
                + " | Celular: " + celular
                + " | Empresa: " + empresa
                + " | Tipo de servicio: " + tipoServicio);
    }

    // Retornar valores para guardar en archivo txt.
    public String datosRegistrar() {
        return nombre + ";" + rut + ";" + celular + ";" + empresa  + ";" + tipoServicio;
    }
}
