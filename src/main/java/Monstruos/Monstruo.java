package Monstruos;

public class Monstruo {
    private int id;
    private String nombre;
    private String especie;
    private int edad;
    private String motivoRechazo;
    private static int cont;

    public Monstruo (int id, String nombre, String especie, int edad, String motivoRechazo) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
        this.motivoRechazo = motivoRechazo;
    }

    /**
     *  Settea cont para que sea el ID mas grande + 1
     *  Metodo estatico para dato estatico
     * @param maxId El id mas grande de la lista
     */

    static public void setCont(int maxId) {
        cont = maxId + 1;
    }

    /**
     * Crea un nuevo ID, un numero mayor al ID mas grande -> ID: 100 / return: 101
     * @return Numero para utilizar como ID
     */
    public static int crearID () {
        return cont++;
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
        return "Nombre: " + this.nombre +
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
