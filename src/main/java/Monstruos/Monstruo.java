package Monstruos;

public class Monstruo {
    private int id;
    private String nombre;
    private String especie;
    private int edad;
    private String motivoRechazo;

    public Monstruo (int id, String nombre, String especie, int edad, String motivoRechazo) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
        this.motivoRechazo = motivoRechazo;
    }

    public int getEdad() {
        return this.edad;
    }

    public String getMotivoRechazo() {
        return this.motivoRechazo;
    }

    public String getEspecie() {
        return this.especie;
    }

    public String getNombre() {
        return this.nombre;
    }

    public int getId() {
        return this.id;
    }

    public void setId (int id) {
        this.id = id;
    }

    public void setNombre (String nombre) {
        this.nombre = nombre;
    }

    public void setEspecie (String especie) {
        this.especie = especie;
    }

    public void setEdad (int edad) {
        this.edad = edad;
    }

    public void setMotivoRechazo (String motivo) {
        this.motivoRechazo = motivo;
    }

    /**
     * Información más compacta
     * @return String con nombre e ID.
     */
    public String getInfoCompacta() {
        return "\nNombre: " + this.nombre +
                "\nID: " + this.id;
    }

    /**
     * Override de toString
     * @return String con la información completa: ID, nombre, especie, edad y motivo de rechazo
     */
    @Override
    public String toString() {
        return "ID:" + this.id +
                "\nNombre: " + this.nombre +
                "\nEspecie: " + this.especie +
                "\nEdad: " + this.edad +
                "\nMotivo de rechazo: " + this.motivoRechazo;
    }

}
