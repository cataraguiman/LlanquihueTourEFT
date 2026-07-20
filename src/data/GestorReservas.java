package data;

import model.Registrable;
import model.*;
import java.util.ArrayList;


public class GestorReservas {
    // Se crea una coleccion polimorfica creando la lista.
    // Se crea la coleccion polimorfica que acepta cualquier objeto que implemente Registrable.
    private ArrayList <Registrable> listaRegistrables = new ArrayList <>();

    // Se crea metodo para registrar la gestion en la lista.
    public void registrarRecurso (Registrable recurso) {
        listaRegistrables.add(recurso);
    }

}
