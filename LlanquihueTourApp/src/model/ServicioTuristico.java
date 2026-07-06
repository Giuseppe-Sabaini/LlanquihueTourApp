package model;

/**
 * Representa un servicio turistico.
 * Contiene la informacion basica compartida por todos los servicios
 * turisticos, como el nombre y la duracion en horas.
 *
 * @Author Giuseppe Sabaini
 * @Version 1.0
 */

public class ServicioTuristico {
    private String nombre;
    private int duracionHoras;

    public ServicioTuristico(String nombre, int duracionHoras) {
        this.nombre = nombre;
        this.duracionHoras = duracionHoras;
    }


    public void mostrarInformacion() {
        System.out.println("Nombre del Servicio: " + getNombre());
        System.out.println("Duracion del Viaje: " + getDuracionHoras() + " horas");

    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(int duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    @Override
    public String toString() {
        return "Nombre del Servicio: " + nombre + " | Duracion en horas del Tour: " + duracionHoras;
    }


}
