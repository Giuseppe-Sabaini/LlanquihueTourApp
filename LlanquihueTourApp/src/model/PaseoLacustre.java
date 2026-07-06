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


    public PaseoLacustre(String nombre, int duracionHoras) {
        super(nombre, duracionHoras);
    }

    public PaseoLacustre(String nombre, int duracionHoras, String tipoEmbarcacion, int personasAbordo) {
        super(nombre, duracionHoras);
        this.tipoEmbarcacion = tipoEmbarcacion;
        this.personasAbordo = personasAbordo;
    }

    @Override
    public void mostrarInformacion () {
        super.mostrarInformacion();
        System.out.println("Tipo de embarcacion: " + getTipoEmbarcacion());
        System.out.println("Personas Abordo: " + getPersonasAbordo());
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
    public String toString() {
        return super.toString() + " | Tipo de Embarcacion: " + tipoEmbarcacion + " | Personas Abordo: " + personasAbordo +" |";
    }
}
