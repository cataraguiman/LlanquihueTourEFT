package model;

// Subclase 2: con herencia.
// Se implementa interface.

public class GuiaTuristico extends Persona implements Registrable {
    protected String especialidad;
    protected String experiencia;

    // Constructor vacío.
    public GuiaTuristico() {
    }

    // Constructor con atributos.
    public GuiaTuristico(String especialidad, String experiencia) {
        this.especialidad = especialidad;
        this.experiencia = experiencia;
    }

    public GuiaTuristico(String nombre, String rut, String celular, String especialidad, String experiencia) {
        super(nombre, rut, celular);
        this.especialidad = especialidad;
        this.experiencia = experiencia;
    }

    // Getter y Setter.
    public String getEspecialidad() {
        return especialidad;
    }

    public GuiaTuristico setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
        return this;
    }

    public String getExperiencia() {
        return experiencia;
    }

    public GuiaTuristico setExperiencia(String experiencia) {
        this.experiencia = experiencia;
        return this;
    }

    // Metodo toString que muestra un resumen de la información del guía turístico.
    // Implementación del metodo definido en la interfaz Registrable.
    @Override
    public void mostrarResumen() {
        System.out.println("|| Guía turistico || "
                + "Nombre: " + nombre
                + " | Rut: " + rut
                + " | Celular: " + celular
                + " | Especialidad: " + especialidad
                + " | Experiencia: " + experiencia);
    }


    // Retornar valores para guardar en archivo txt.
    public String datosRegistrar() {
        return nombre + ";" + rut + ";" + celular + ";" + experiencia  + ";" + especialidad;
    }
}
