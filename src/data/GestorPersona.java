package data;
import model.Registrable;
import java.util.ArrayList;
import model.*;
import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import model.PaqueteTuristico;


public class GestorPersona {

    private ArrayList<Registrable> listaRegistrables = new ArrayList <>();

    // Se crea metodo para registrar la gestion en la lista.
    public void registrarRecurso (Registrable recurso) {
        listaRegistrables.add(recurso);
    }

    public ArrayList <Registrable> getLista () { return listaRegistrables; }

    // Método que guarda un turista en un archivo de texto.
    public void guardarTuristaTXT(Turista turista) {

        try {

            BufferedWriter bw = new BufferedWriter(new FileWriter("resources/turistas.txt", true));

            // Metodo que registra en archivo txt.
            bw.write(turista.datosRegistrar());

            bw.newLine();

            bw.close();

        } catch (IOException e) {

            System.out.println("Error al guardar el turista en el archivo."+  e);

        }

    }

    // Método que guarda un guía turístico en un archivo de texto.
    public void guardarGuiaTuristicoTXT(GuiaTuristico guiaturistico) {

        try {

            BufferedWriter bw = new BufferedWriter(new FileWriter("resources/guiasturisticos.txt", true));

            // Metodo que registra en archivo txt.
            bw.write(guiaturistico.datosRegistrar());

            bw.newLine();

            bw.close();

        } catch (IOException e) {

            System.out.println("Error al guardar el guía turístico en el archivo."+  e);

        }

    }

    // Método que guarda un proveedor turístico en un archivo de texto.
    public void guardarProveedorTuristicoTXT(ProveedorTuristico proveedorturistico) {

        try {

            BufferedWriter bw = new BufferedWriter(new FileWriter("resources/proveedoresturisticos.txt", true));

            // Metodo que registra en archivo txt.
            bw.write(proveedorturistico.datosRegistrar());

            bw.newLine();

            bw.close();

        } catch (IOException e) {

            System.out.println("Error al guardar el proveedor turístico en el archivo."+  e);

        }

    }

    // Método que guarda un paquete turístico en un archivo de texto.
    public void guardarPaqueteTuristicoTXT(PaqueteTuristico paqueteturistico) {

        try {

            BufferedWriter bw = new BufferedWriter(new FileWriter("resources/paquetesturisticos.txt", true));

            // Metodo que registra en archivo txt.
            bw.write(paqueteturistico.datosRegistrar());

            bw.newLine();

            bw.close();

        } catch (IOException e) {

            System.out.println("Error al guardar el paquete turistico en el archivo."+  e);

        }

    }

    // Método que guarda una reserva en un archivo de texto.
    public void guardarReservaTXT(Reserva reserva) {

        try {

            BufferedWriter bw = new BufferedWriter(new FileWriter("resources/reservas.txt", true));

            // Metodo que registra en archivo txt.
            bw.write(reserva.datosRegistrar());

            bw.newLine();

            bw.close();

        } catch (IOException e) {

            System.out.println("Error al guardar la reserva en el archivo."+  e);

        }

    }


    // Método que carga los paquetes turísticos desde el archivo de texto.
    public ArrayList<PaqueteTuristico> cargarPaquetesTXT() {

        // Se crea una lista vacía para almacenar los paquetes turísticos leídos desde el archivo.
        ArrayList<PaqueteTuristico> listaPaquetes = new ArrayList<>();

        try {
            // Se abre el archivo.
            BufferedReader br = new BufferedReader(
                    new FileReader("resources/paquetesturisticos.txt"));

            // Variable que almacenará cada línea leída del archivo.
            String linea;

            // Lectura de líneas.
            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(";");

                String nombre = datos[0];
                String tipoTour = datos[1];
                double precio = Double.parseDouble(datos[2]);

                // Se instancia objeto.
                PaqueteTuristico paquete = new PaqueteTuristico(
                        nombre,
                        tipoTour,
                        precio);

                // Se agrega el paquete turístico a la lista.
                listaPaquetes.add(paquete);
            }

            // Se cierra el archivo.
            br.close();


        } catch (IOException e) {

            System.out.println("Error al leer el archivo.");

        }
        return listaPaquetes;
    }



    // Método que carga las reservas desde el archivo de texto.
    public ArrayList<Reserva> cargarReservasTXT() {

        // Se crea una lista vacía para almacenar las reservas leídas desde el archivo.
        ArrayList<Reserva> listaReservas = new ArrayList<>();


        try {

            // Se abre el archivo de reservas.
            BufferedReader br = new BufferedReader(
                    new FileReader("resources/reservas.txt"));

            // Variable que almacenará cada línea leída del archivo.
            String linea;

            // Lectura de líneas.
            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(";");

                String fechaReserva = datos[0];
                String cantidadPersonas = datos[1];
                String nombrePaquete = datos[2];

                // Se obtiene la lista de paquetes turísticos.
                ArrayList<PaqueteTuristico> listaPaquetes = cargarPaquetesTXT();

                // Variable que almacenará el paquete encontrado.
                PaqueteTuristico paqueteEncontrado = null;

                // Se busca el paquete turístico según el nombre leído del archivo.
                for (PaqueteTuristico paquete : listaPaquetes) {

                    if (paquete.getNombre().equalsIgnoreCase(nombrePaquete)) {

                        paqueteEncontrado = paquete;
                        break;

                    }

                }

                // Se crea el objeto Reserva utilizando los datos leídos del archivo.
                Reserva reserva = new Reserva(
                        fechaReserva,
                        cantidadPersonas,
                        paqueteEncontrado);

                // Se agrega la reserva a la lista.
                listaReservas.add(reserva);
            }
            // Se cierra el archivo.
            br.close();




        } catch (IOException e) {

            System.out.println("Error al leer el archivo.");

        }

        return listaReservas;
    }






    // Verifica si ya existe un paquete turístico con el mismo nombre.
    public boolean existePaquete(PaqueteTuristico paqueteTuristico) {

        ArrayList<PaqueteTuristico> listaPaquetes = cargarPaquetesTXT();

        for (PaqueteTuristico paquete : listaPaquetes) {

            if (paquete.getNombre().trim().equalsIgnoreCase(paqueteTuristico.getNombre().trim())) {
                return true;
            }

        }

        return false;
    }

}


