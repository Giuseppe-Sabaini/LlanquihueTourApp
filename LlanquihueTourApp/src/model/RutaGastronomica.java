package model;
/**
 * Representa una ruta gastronomica.
 * Hereda las caracteristicas basicas de un servicio turistico y
 * agrega informacion sobre el numero de paradas y la comida que
 * se consume durante el recorrido.
 *
 * @Author Giuseppe Sabaini
 * @Version 1.0
 */
public class RutaGastronomica extends ServicioTuristico {
    private int numeroDeParadas;
    private String comidaConsumida;

    public RutaGastronomica(String nombre, int duracionHoras, String lugarTuristico, int numeroDeParadas, String comidaConsumida) {
        super(nombre, duracionHoras, lugarTuristico);
        this.numeroDeParadas = numeroDeParadas;
        this.comidaConsumida = comidaConsumida;
    }

    public RutaGastronomica(String nombre, int duracionHoras, String lugarTuristico ) {
        super(nombre, duracionHoras, lugarTuristico);
        this.numeroDeParadas = numeroDeParadas;
        this.comidaConsumida = comidaConsumida;
    }


    public int getNumeroDeParadas() {
        return numeroDeParadas;
    }

    public void setNumeroDeParadas(int numeroDeParadas) {
        this.numeroDeParadas = numeroDeParadas;
    }

    public String getComidaConsumida() {
        return comidaConsumida;
    }

    public void setComidaConsumida(String comidaConsumida) {
        this.comidaConsumida = comidaConsumida;
    }



    @Override
    public void mostrarResumen() {
        System.out.println("|Nombre Del Tour: " + getNombre() + "| Duracion del Tour: " + getDuracionHoras() + " horas" + "| Lugar Turistico: " + getLugarTuristico() + "| Numero de paradas del Tour: " + numeroDeParadas + "| Comida Consumida: " + comidaConsumida + " |");

    }
}

