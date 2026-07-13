package model;

/**
 * Representa un servicio turistico.
 * Contiene la informacion basica compartida por todos los servicios
 * turisticos, como el nombre y la duracion en horas.
 * Y contiene un implements de una interface llamada Registrable
 *
 * @Author Giuseppe Sabaini
 * @Version 1.0
 */

public class ServicioTuristico implements Registrable {
    private String nombre;
    private int duracionHoras;
    private String lugarTuristico;

    public ServicioTuristico(String nombre, int duracionHoras, String lugarTuristico) {
        this.nombre = nombre;
        this.duracionHoras = duracionHoras;
        this.lugarTuristico = lugarTuristico;
    }


    public String getLugarTuristico() {
        return lugarTuristico;
    }

    public void setLugarTuristico(String lugarTuristico) {
        this.lugarTuristico = lugarTuristico;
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
    public void mostrarResumen() {

        System.out.println("| Mostrando nombre Del tour: " + nombre + "| Duracion Del Viaje: " + duracionHoras + "| Lugar Turistico: " + lugarTuristico);

    }

}
