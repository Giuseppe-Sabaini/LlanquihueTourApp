package model;
/**
 * Esta clase representa una excursion cultural.
 * Hereda las caracteristicas basicas de un servicio turistico y
 * agrega informacion sobre el lugar historico y la ciudad donde se realiza.
 *
 * @Author Giuseppe Sabaini
 * @Version 1.0
 */

public class ExcursionCultural extends ServicioTuristico {
    private String lugarHistorico;
    private String ciudadActual;

    public ExcursionCultural(String nombre, int duracionHoras) {
        super(nombre, duracionHoras);
    }

    public ExcursionCultural(String nombre, int duracionHoras, String lugarHistorico, String ciudadActual) {
        super(nombre, duracionHoras);
        this.lugarHistorico = lugarHistorico;
        this.ciudadActual = ciudadActual;
    }

    public String getLugarHistorico() {
        return lugarHistorico;
    }

    public void setLugarHistorico(String lugarHistorico) {
        this.lugarHistorico = lugarHistorico;
    }

    public String getCiudadActual() {
        return ciudadActual;
    }

    public void setCiudadActual(String ciudadActual) {
        this.ciudadActual = ciudadActual;
    }

    @Override
    public String toString() {
        return super.toString() + " | Lugar Historico: " + lugarHistorico + " | Ciudad Actual: " + ciudadActual + " |";
    }
}
