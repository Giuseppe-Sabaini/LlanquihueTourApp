package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import java.util.ArrayList;

/**
 * Esta clase gestiona los distintos servicios turisticos disponibles para Llanquihue Tour.
 * Almacena Excursiones culturales, paseos lacustres y rutas Gastronomicas.
 *
 * @Author Giuseppe Sabaini
 * @Version 1.0
 */

public class GestorServicios {

    private ArrayList<ExcursionCultural> excursiones = new ArrayList<>();
    private ArrayList<PaseoLacustre> paseoLacustres = new ArrayList<>();
    private ArrayList<RutaGastronomica> rutasGastronomicas = new ArrayList<>();

    public GestorServicios() {

        excursiones.add(new ExcursionCultural("Llanquihue Tour Excursion Cultural",5,"Muelle de Llanquihue","Los Lagos"));
        excursiones.add(new ExcursionCultural("Llanquihue Tour Excursion Cultural", 10," Piedraplén","Calbuco"));
        paseoLacustres.add(new PaseoLacustre("Llanquihue Tour Paseo Lacustre",7,"Velero",8));
        paseoLacustres.add(new PaseoLacustre("Llanquihue Tour Paseo Lacustre",4,"Lancha Turistica",5));
        rutasGastronomicas.add(new RutaGastronomica("Rutas Gastronomicas de Llanquihue",3,4,"Hamburgesas"));
        rutasGastronomicas.add(new RutaGastronomica("Rutas Gastronomicas de Llanquihue",2,3,"Empanadas"));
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

}

