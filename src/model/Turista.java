package model;

// Subclase 1: hereda o extiende de la clase Persona.
// Se implementa la interface.

public class Turista extends Persona implements Registrable {
    protected String idioma;
    protected String email;

    // Constructor vacío.
    public Turista() {
    }

    // Constructor con atributos.

    public Turista(String idioma, String email) {
        this.idioma = idioma;
        this.email = email;
    }

    public Turista(String nombre, String rut, String celular, String idioma, String email) {
        super(nombre, rut, celular);
        this.idioma = idioma;
        this.email = email;
    }

    // Getter y Setter.


    public String getIdioma() {
        return idioma;
    }

    public Turista setIdioma(String idioma) {
        this.idioma = idioma;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public Turista setEmail(String email) {
        this.email = email;
        return this;
    }

    // Metodo implementado desde la interfaz Registrable que muestra un resumen del turista.
    @Override
    public void mostrarResumen() {
        System.out.println("|| Turista || "
                + "Idioma: " + idioma
                + " | Email: " + email);
    }

    // Retornar valores para guardar en archivo txt.
    public String datosRegistrar() {
        return nombre + ";" + rut + ";" + celular + ";" + idioma  + ";" + email;
    }


}
