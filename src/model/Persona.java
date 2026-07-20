package model;

// Clase 1: Clase base declarada abstracta y con atributos protegidos.
public abstract class Persona {
    protected String nombre;
    protected String rut;
    protected String celular;

    // Constructor vacío.
    public Persona() {
    }

    // Constructor con atributos.
    public Persona(String nombre, String rut, String celular) {
        this.nombre = nombre;
        this.rut = rut;
        this.celular = celular;
    }

    // Al ser una clase abstracta, no se crean getter y setters.
    // Se busca que esta clase herede los atributos nombre y código.
    // Los objetos se crean en las subclases.

}
