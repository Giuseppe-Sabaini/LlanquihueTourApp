package model;
/**
 * Esta clase representa un paseo lacustre.
 * Hereda las caracteristicas basicas de un servicio turistico y
 * agrega informacion sobre el tipo de embarcacion y la cantidad de
 * personas que pueden ir abordo.
 *
 * @Author Giuseppe Sabaini
 * @Version 1.0
 */
public class PaseoLacustre extends ServicioTuristico {
    private String tipoEmbarcacion;
    private int personasAbordo;

    public PaseoLacustre(String nombre, int duracionHoras, String lugarTuristico, String tipoEmbarcacion, int personasAbordo) {
        super(nombre, duracionHoras, lugarTuristico);
        this.tipoEmbarcacion = tipoEmbarcacion;
        this.personasAbordo = personasAbordo;
    }


    public String getTipoEmbarcacion() {
        return tipoEmbarcacion;
    }

    public void setTipoEmbarcacion(String tipoEmbarcacion) {
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    public int getPersonasAbordo() {
        return personasAbordo;
    }

    public void setPersonasAbordo(int personasAbordo) {
        this.personasAbordo = personasAbordo;
    }

    @Override
    public void mostrarResumen() {
        System.out.println("|Nombre Del Tour: " + getNombre() + "| Duracion Del Tour: " + getDuracionHoras() + " Horas" + "| Lugar Turistico: " + getLugarTuristico() + "| Tipo de Embarcacion: " + tipoEmbarcacion + "| Personas abordo: " + personasAbordo + " Personas |");
    }
}
