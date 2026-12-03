package Monstruos;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.lang.reflect.Type;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;

import com.google.gson.Gson;
/*
    TODO
        ADAPTAR EL USUARIO TEXTO
        CAMBIAR EL ID PARA QUE SEA AÑADIDO CUANDO SE CREA UN USUARIO

 */

public class GestorMonstruos {
    private ArrayList<Monstruo> listaMonstruos = new ArrayList<>();
    private final Gson gson = new Gson();
    private final String NOMBRE_ARCHIVO = "monstruos.json";

    final int CANCELAR_NUMERO = -5;

    /**
     * Guarda el arraylist actual en el fichero monstruos.json
     * Sobreescribe el archivo
     * Al sobreescribir el contenido queda en una linea
     */
    private void guardarCambios () {
        try (FileWriter fw = new FileWriter(NOMBRE_ARCHIVO)) {
            System.out.println("\n[!] Guardando cambios...\n");
            gson.toJson(listaMonstruos,fw);
        } catch (IOException e) {
            System.out.println("\n[!] Ooops, ha habido un error!\n");
        }
    }

    /**
     * Pide retorna y comprueba el texto del usuario modificandolo para que la primera letra sea mayuscula.
     * Comprueba que el input sea de mas de 3 caracteres.
     * @param sc Scanner para el input
     * @return String con el nombre y la primera letra mayuscula, null cuando se cancela!
     */
    private String inputUsuarioTexto(Scanner sc, boolean min) {
        StringBuilder nombre = new StringBuilder();
        int minimoChars = 1;

        if (min) {
            minimoChars = 3;
        }

        do {
            if (!nombre.isEmpty()) {
                System.out.println("Debe de tener mas de 3 letras y no contener numeros");
            }
            System.out.println("\n[!] (C|c) Para cancelar");
            System.out.print("# Introduce: ");
            String inputNombre = sc.nextLine().toLowerCase();

            if (!Pattern.matches("[Cc]$",inputNombre)) {
                nombre.append(inputNombre);
            } else {
                return null;
            }

        } while(!Pattern.matches("[a-z ]",nombre.toString()) && nombre.length() < minimoChars);

        nombre.replace(0,1,Character.toString(nombre.charAt(0)).toUpperCase()); // El primer caracter a mayuscula

        return nombre.toString();
    }

    /**
     * Utilizado para pedir input de numeros
     * @param sc Scanner para pedir input
     * @return int del ID seleccionado / -5 SI SE CANCELA!
     */
    public int inputUsuarioNumeros(Scanner sc) {
        int id = -1;

        do {
            System.out.println("\n[!] (c|C) para cancelar");
            System.out.print("# Introduce: ");

                String input = sc.nextLine();
                if (!Pattern.matches("[cC]$",input)){
                    try {
                        id = Integer.parseInt(input);
                    } catch (NumberFormatException e) {
                        System.out.println("\n[!] Introduzca un valor numerico!\n");
                    }
                } else {
                    id = CANCELAR_NUMERO;
                }


        } while (id < 0 && id != CANCELAR_NUMERO);

        return id;
    }

    /**
     * Comprueba la sintaxis del archivo e imprime las entradas erroneas (puede que no acierte siempre!)
     * Utilizados recursos web:
     * baeldung.com/java-indexes-regex-pattern-matches
     * regex101.com/r/xIVLd0/1
     * @throws IOException Si no se encuentra el archivo
     */
    private void comprobarSintaxis () throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(NOMBRE_ARCHIVO))) {
            String line;

            StringBuilder completo = new StringBuilder();

            // Formato de array de monstruos en json
            // TANTO ROLLO Y AL FINAL NI SIQUIERA COMPRUEBA SI SON ID-NOMBRE-ETC PORQUE AL CAMBIAR EL STRING DEL JSON NO DA SINTAX ERROR :D
            // PODRIA SER PERFECTAMENTE "\\w:[expresion_dato]" :)

            Pattern pattern = Pattern.compile("(\\{(\"id\":\\d+,)(\"nombre\":\"[\\w Á-Úá-ú]+\",)(\"especie\":\"[\\w Á-Úá-ú]+\",)(\"edad\":\\d+,)(\"motivoRechazo\":\"[\\w Á-Úá-ú]+\"},?))"); // .-. no tocar nunca mas

            while ((line = br.readLine()) != null) {
                completo.append(line.strip());
            }

            Matcher matcher = pattern.matcher(completo.toString());

            String resultado = matcher.replaceAll("");

            System.out.println("\n[!] Oh oh, las siguientes entradas tienen algo mal!\n");
            System.out.println(resultado);

            System.out.println("\n[!] Porfavor, arregla el fichero para utilizar el programa");
            System.out.println("[!] En caso de ser ] o [ lo mostrado significa que el carácter contrario no existe en el archivo.\n");

        }
    }

    /**
     * Obtiene un ArrayList de monstruos desde el archivo JSON
     * @throws IOException Cuando no se puede encontrar el archivo
     * @throws JsonSyntaxException Cuando el archivo tiene formato incorrecto
     */
    public boolean setListaMonstruos() throws IOException {

        // Retorna java.util.ArrayList<Monstruos.Monstruo>
        Type tipoLista = new TypeToken<ArrayList<Monstruo>>(){}.getType();

        // Guarda en una variable de tipo Type (utilizada para almacenar tipos de datos)
        // un nuevo token con las caracteristicas del arraylist de tipo monstruo
        // guardando asi sus atributos para ser comparados en el formato al leer con gson

        try (FileReader fr = new FileReader(NOMBRE_ARCHIVO)) {
            // GSON acepta como argumentos el lector (fr) y el tipo de dato que tiene que leer (tipolista)

            try {
                listaMonstruos = gson.fromJson(fr,tipoLista);
            } catch (JsonSyntaxException e) {
                comprobarSintaxis();
                return false;
            }
        } catch (JsonIOException e) {
            System.out.println("\n[!] Problema al leer el archivo!\n");
        }

        // Al registrar nuevos monstruos, el ID tiene sera un numero mas grande que el ID mas grande
        // gson.fromJson no utiliza el constructor, los añade directamente de alguna manera, entonces no se podra añadir
        // al constructor para que sea if id > contador -> contador = id entonces recorro la lista y consigo el mas grande
        // La lista puede no estar ordenada, entonces la recorro toda
        if (!listaMonstruos.isEmpty()) {
            int maxId = 0;
            for (Monstruo m : listaMonstruos) {
                if (m.getId() > maxId) {
                    maxId = m.getId();
                }
            }
            Monstruo.setCont(maxId); // Si la lista esta vacia le llega 0
        }

        return true;
    }

    /**
     * Muestra todos los registros almacenados en el ArrayList listaMonstruos
     * En caso de estar vacio muestra un mensaje
     */
    public void mostrarTodos(boolean compacta) {
        if (listaMonstruos != null) {
            if (listaMonstruos.isEmpty()) {
                System.out.println("\n[!] No se encuentran registros.\n");
            } else {
                for (Monstruo m : listaMonstruos) {
                    System.out.println("----- Monstruo -----");
                    if (compacta) {
                        System.out.println(m.getInfoCompacta());
                    } else {
                        System.out.println(m);
                    }
                    System.out.println("--------------------");
                }
            }
        } else {
            System.out.println("\n[!] Ha habido un error! No se puede conseguir la lista de Monstruos.\n");
        }
    }

    /**
     * Recorre el ArrayList de Monstruos y para al obtener una coincidencia
     * @param id Integer utilizado para comparar con los id de la lista
     * @return Null si no existe coincidencia, Objeto Monstruo en caso de encontrar
     */
    private Monstruo conseguirMonstruoPorID(int id) {
        if (!listaMonstruos.isEmpty()) {
            int cont = 0;
            Monstruo coincidencia = null;
            Monstruo recorrido = listaMonstruos.getFirst();

            while (cont < listaMonstruos.size() && recorrido.getId() != id) {
                recorrido = listaMonstruos.get(cont);
                cont++;
            }

            if (recorrido.getId() == id) {
                coincidencia = recorrido;
            }

            return coincidencia;

        } else {
            return null;
        }
    }

    public void adoptarMonstruo (Scanner sc) {
        mostrarTodos(true);
        System.out.println("ID");
        Monstruo monstruo;
        int id;

        do {
            id = inputUsuarioNumeros(sc);
            monstruo = conseguirMonstruoPorID(id);

            // AAB1 ADAPTAR EL USUARIO TEXTO
            if (monstruo != null) {
                System.out.println("\n" + monstruo + "\n");
                System.out.println("¿Seguro que " + monstruo.getNombre() + " ha sido adoptado? (S|s)");
                String confirmacion = inputUsuarioTexto(sc,false);

                if (confirmacion != null) {
                    if (confirmacion.toLowerCase().charAt(0) == 's') {
                        System.out.println("\nAdoptando a " + monstruo.getNombre() + " :)...");
                        listaMonstruos.remove(monstruo);
                        guardarCambios();
                    }
                }

            } else if (id != CANCELAR_NUMERO) {
                System.out.println("\n[!] El ID introducido no existe!\n");
            }
        } while (monstruo == null && id != CANCELAR_NUMERO);
    }

    /**
     * Utiliza conseguirMonstruoPorID para obtener la informacion de un monstruo por codigo.
     * @param sc Scanner utilizado para que el usuario introduzca el ID.
     */
    public void mostrarMonstruoPorID (Scanner sc) {
        System.out.println("\nID");
        int id = inputUsuarioNumeros(sc);

        if (!listaMonstruos.isEmpty() && id != CANCELAR_NUMERO) {
            Monstruo m = conseguirMonstruoPorID(id);
            if (m != null) {
                System.out.println("\n--- Monstruo seleccionado ----\n");
                System.out.println(m);
            } else {
                System.out.println("\n[!] No han habido coincidencias!\n");
            }
        } else {
            System.out.println("\n[!] La lista esta vacia\n");
        }
    }

    /**
     * Menu utilizado para registrar un monstruo en el menu principal
     * @param sc Scanner
     */
    public void menuRegistrarMonstruo(Scanner sc) {
        System.out.println("\n--- Registrar un monstruo ---\n");

        String nombre = inputUsuarioTexto(sc,true);

        if (nombre != null) {
            int id = Monstruo.crearID();

            if (id == 0) { id++; }

            System.out.println("\nEdad");
            int edad = inputUsuarioNumeros(sc);

            if (edad != CANCELAR_NUMERO) { // Para que se pueda cancelar en edad
                System.out.println("\nEspecie");
                String especie = inputUsuarioTexto(sc,true);

                if (especie != null) { // Para que se pueda cancelar en especie
                    System.out.println("\nMotivo de rechazo");
                    String motivo = inputUsuarioTexto(sc,true);

                    listaMonstruos.add(new Monstruo(id,nombre,especie,edad,motivo));

                    guardarCambios();
                }

            }
        } else {
            System.out.println("yay");
        }
    }

    /**
     *  Menu para modificarMonstruo, se encarga de mostrar la informacion,
     *  realizar las comprobaciones y modificar el monstruo seleccionado.
     *
     * @param sc Scanner
     * @param monstruo Objeto monstruo a modificar
     */
    private void menuModMonstruo(Scanner sc, Monstruo monstruo) {
        System.out.println("\n" + monstruo.getInfoCompacta());

        final int OP_ID = 1;
        final int OP_NOMBRE = 2;
        final int OP_ESPECIE = 3;
        final int OP_EDAD = 4;
        final int OP_RECHAZO = 5;
        final int OP_GUARDAR = 6;
        int opcion;

        do {
            System.out.println("""
                        \nOpciones
                    1.- ID
                    2.- Nombre
                    3.- Especie
                    4.- Edad
                    5.- Motivo Rechazo
                    6.- Guardar cambios
                    0.- Salir
                    """);

            opcion = inputUsuarioNumeros(sc);

            switch (opcion) {

                case OP_ID -> {
                    System.out.println("\nID: " + monstruo.getId() + "\n");
                    System.out.println("Nuevo ID");

                    int id = inputUsuarioNumeros(sc);

                    if (conseguirMonstruoPorID(id) == null) { // Para comprobar que no haya otro monstruo con el mismo id
                        monstruo.setId(id);
                    } else {
                        System.out.println("\n[!] Ya existe un registro con ese codigo!\n");
                    }

                    System.out.println("\nNuevo ID: " + monstruo.getId());

                }

                case OP_NOMBRE -> {
                    System.out.println("\nNombre:" + monstruo.getNombre() + "\n");
                    System.out.println("Nuevo nombre");
                    monstruo.setNombre(inputUsuarioTexto(sc,true));

                    System.out.println("\nNuevo nombre: " + monstruo.getNombre() + "\n");
                }

                case OP_ESPECIE -> {
                    System.out.println("\nEspecie: " + monstruo.getEspecie() + "\n");
                    System.out.println("Nueva especie");

                    monstruo.setEspecie(inputUsuarioTexto(sc,true));

                    System.out.println("\nNueva especie: " + monstruo.getEspecie() + "\n");
                }

                case OP_EDAD -> {
                    System.out.println("\nEdad: " + monstruo.getEdad() + "\n");
                    System.out.println("Nueva edad");

                    monstruo.setEdad(inputUsuarioNumeros(sc));

                    System.out.println("\nNueva edad: " + monstruo.getEdad() + "\n");
                }

                case OP_RECHAZO -> {
                    System.out.println("\nMotivo de rechazo: " + monstruo.getMotivoRechazo() + "\n");
                    System.out.println("Nuevo motivo de rechazo");

                    monstruo.setMotivoRechazo(inputUsuarioTexto(sc,true));

                    System.out.println("\nNuevo motivo: " + monstruo.getMotivoRechazo() + "\n");
                }

                case OP_GUARDAR -> {
                    System.out.println("\n[!] ¿Desea guardar los cambios? (Ss/Nn)\n");
                    System.out.print("# Selecciona: ");

                    char confirmar = sc.nextLine().toLowerCase().charAt(0);

                    if (confirmar == 's') {
                        guardarCambios();
                    }

                }
            }

        } while (opcion != 0);
    }

    /**
     * Clase principal para la modificacion del monstruo
     * Utiliza menuModMonstruo para menu y gestion
     * @param sc Scanner para Input
     */
    public void modificarMonstruo (Scanner sc) {
        if (!listaMonstruos.isEmpty()) {
            System.out.println("\nID");
            int id = inputUsuarioNumeros(sc);

            if (id >= 0) {
                Monstruo m = conseguirMonstruoPorID(id);

                if (m != null) {
                    menuModMonstruo(sc,m);
                } else {
                    System.out.println("\n[!] No se ha encontrado el monstruo!\n");
                }
            }
        } else {
            System.out.println("\n[!] La lista esta vacia!\n");
        }
    }

}