package data;

import model.*;

import java.util.ArrayList;

/**
 * Esta clase gestiona los distintos servicios turisticos disponibles para Llanquihue Tour.
 * Se encarga de almacenar y administrar elementos que implementa la interfaz Registrable,
 * tales como Excursion Cultural, Paseo Lacustre, y Ruta Gastronomica, aplicando el concepto
 * de polimorfismo
 *
 *
 * @Author Giuseppe Sabaini
 * @Version 1.0
 */

public class GestorEntidades {


    private ArrayList<Registrable> resumen = new ArrayList<>();

    public GestorEntidades(){

        resumen.add(new ExcursionCultural("Excursion Llanquihue", 2, "Casa Schobitz", "Casa Werner Raddatz","Llanquihue"));
        resumen.add(new RutaGastronomica("Excursion Gastronomica", 4, "La Primera Restaurant",2,"Chuletas Ahumadas"));
        resumen.add(new PaseoLacustre("Escursion Lacustre", 5,"Muelle de Llanquihue","Bote",6));
    }

    public void agregarServicio(Registrable servicio) {
        resumen.add(servicio);
    }

    public ArrayList<Registrable> getResumen() {
        return resumen;
    }

}


