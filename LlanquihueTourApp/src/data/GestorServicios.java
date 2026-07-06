package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;

import java.util.ArrayList;

/**
 * Esta clase gestiona los distintos servicios turisticos disponibles para Llanquihue Tour.
 * Almacena Excursiones culturales, paseos lacustres y rutas Gastronomicas.
 * Añade Polimorfismo.
 *
 *
 * @Author Giuseppe Sabaini
 * @Version 1.0
 */

public class GestorServicios {

    private ArrayList<ExcursionCultural> excursiones = new ArrayList<>();
    private ArrayList<PaseoLacustre> paseoLacustres = new ArrayList<>();
    private ArrayList<RutaGastronomica> rutasGastronomicas = new ArrayList<>();

    //Esto es para Coleccion Polimorfica
    private ArrayList<ServicioTuristico> servicios = new ArrayList<>();





    public GestorServicios() {

        excursiones.add(new ExcursionCultural("Llanquihue Tour Excursion Cultural",5,"Muelle de Llanquihue","Los Lagos"));
        excursiones.add(new ExcursionCultural("Llanquihue Tour Excursion Cultural", 10," Piedraplén","Calbuco"));
        paseoLacustres.add(new PaseoLacustre("Llanquihue Tour Paseo Lacustre",7,"Velero",8));
        paseoLacustres.add(new PaseoLacustre("Llanquihue Tour Paseo Lacustre",4,"Lancha Turistica",5));
        rutasGastronomicas.add(new RutaGastronomica("Rutas Gastronomicas de Llanquihue",3,4,"Hamburgesas"));
        rutasGastronomicas.add(new RutaGastronomica("Rutas Gastronomicas de Llanquihue",2,3,"Empanadas"));


        servicios.add(new ExcursionCultural("Excursion Cultural",3,"Museo Isla Negra","El Quisco"));
        servicios.add(new ExcursionCultural("Excursion Cultural",1,"Iglesia de Loncotoro","Llanquihue"));
        servicios.add(new PaseoLacustre("Paseo Lacustre",6,"Lancha",3));
        servicios.add(new PaseoLacustre("Paseo Lacustre",7,"Bote",4));
        servicios.add(new RutaGastronomica("Ruta Gastronomica",2,3,"Pastel de Choclo"));
        servicios.add(new RutaGastronomica("Ruta Gastronomica",4,2,"Empanadas"));

    }





    public ArrayList<ExcursionCultural> getExcursiones() {
        return excursiones;
    }

    public ArrayList<PaseoLacustre> getPaseoLacustres() {
        return paseoLacustres;
    }

    public ArrayList<RutaGastronomica> getRutasGastronomicas(){
        return rutasGastronomicas;
    }

    public ArrayList<ServicioTuristico> getServicios(){
        return servicios;
    }
}

