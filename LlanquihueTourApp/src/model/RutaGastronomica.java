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

    public RutaGastronomica(String nombre, int duracionHoras) {
        super(nombre, duracionHoras);
    }

    public RutaGastronomica(String nombre, int duracionHoras, int numeroDeParadas, String comidaConsumida) {
        super(nombre, duracionHoras);
        this.numeroDeParadas = numeroDeParadas;
        this.comidaConsumida = comidaConsumida;
    }

    @Override
    public void mostrarInformacion(){
        super.mostrarInformacion();
        System.out.println("Numero de paradas: " + getNumeroDeParadas());
        System.out.println("Comida Consumida: " + getComidaConsumida());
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
    public String toString() {
        return super.toString() + " | Numero de veces Paradas: " + numeroDeParadas + " | Comida Consumida: " + comidaConsumida + " |";
    }
}
