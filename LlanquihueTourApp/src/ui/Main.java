package ui;
import model.ExcursionCultural;
import data.GestorServicios;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;

/**
 * Clase principal del sistema de Llanquihue Tour.
 * Inicia la ejecucion del programa y muestra por pantalla
 * los distintos servicios turisticos.
 *
 * @Author Giuseppe Sabaini
 * @Version 1.0
 */

public class Main {

    public static void main(String[] args) {

        System.out.println("----BIENVENIDO A LLANQUIHUE TOUR----");
        System.out.println("");
        System.out.println("----SERVICIOS DE EXCURSIÓN CULTURAL----");


        GestorServicios gestor = new GestorServicios();


        for (ExcursionCultural excursion : gestor.getExcursiones()) {
            System.out.println(excursion);
        }

        System.out.println("");
        System.out.println("----- PASEOS LACUSTRES -----");
        for (PaseoLacustre paseo : gestor.getPaseoLacustres()) {
            System.out.println(paseo);
        }

        System.out.println("");
        System.out.println("----- RUTA GASTRONOMICA -----");
        for (RutaGastronomica rutaGastronomica : gestor.getRutasGastronomicas()) {
            System.out.println(rutaGastronomica);
        }

        System.out.println("");
        System.out.println("----- SERVICIOS TURISTICOS -----");
        for (ServicioTuristico servicio : gestor.getServicios()) {
            servicio.mostrarInformacion();
            System.out.println("");
        }


    }


}
