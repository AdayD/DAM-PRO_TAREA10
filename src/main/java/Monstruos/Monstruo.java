package Monstruos;

public class Monstruo {
    private int id;
    private String nombre;
    private String especie;
    private int edad;
    private String motivoRechazo;

    public String getNombre () {
        return this.nombre;
    }

    public Monstruo (int id, String nombre, String especie, int edad, String motivoRechazo) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
        this.motivoRechazo = motivoRechazo;
    }

    @Override
    public String toString() {
        return "ID:" + this.id +
                "\nNombre:" + this.nombre +
                "\nEspecie:" + this.especie +
                "\nEdad:" + this.edad;
    }
}
