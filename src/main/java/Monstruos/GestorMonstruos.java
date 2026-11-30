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

public class GestorMonstruos {
    private ArrayList<Monstruo> listaMonstruos = new ArrayList<>();
    private final Gson gson = new Gson();
    private final String NOMBRE_ARCHIVO = "monstruos.json";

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
     * @return String con el nombre y la primera letra mayuscula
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
            System.out.print("# Introduce: ");
            nombre.append(sc.nextLine().toLowerCase());

        } while(!Pattern.matches("[a-z ]",nombre.toString()) && nombre.length() < minimoChars);

        nombre.replace(0,1,Character.toString(nombre.charAt(0)).toUpperCase()); // El primer caracter a mayuscula

        return nombre.toString();
    }

    /**
     * Utilizado para pedir input de numeros
     * @param sc Scanner para pedir input
     * @return int del ID seleccionado
     */
    public int inputUsuarioNumeros(Scanner sc) {
        int id = -1;

        do {
            System.out.print("# Introduce: ");
            try {
                id = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("\n[!] Introduzca un valor numerico!\n");
            }
        } while (id < 0);

        return id;
    }

    /**
     * Comprueba la sintaxis del archivo y hago un intento por corregirlo
     * Utilizados recursos web:
     * baeldung.com/java-indexes-regex-pattern-matches
     * regex101.com/r/xIVLd0/1
     * @throws IOException Si no se encuentra el archivo
     */
    private void comprobarSintaxis () throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(NOMBRE_ARCHIVO))) {

            String line;
            StringBuilder sb = new StringBuilder();

            while ((line = br.readLine()) != null) {
                sb.append(line);
            }

            // https://regex101.com/r/xIVLd0/1
            Pattern pattern = Pattern.compile("(\\{(\"id\":\\d+,)(\"nombre\":\"[\\w á-ú]+\",)(\"especie\":\"[\\w á-ú]+\",)(\"edad\":\\d+,)(\"motivoRechazo\":\"[\\w á-ú]+\"},?))"); // .-.
            Matcher matcher = pattern.matcher(sb.toString());

            while (matcher.find()) {
                System.out.println(matcher.group());
            }

            //System.out.println(sb.toString());
        }
    }

    /**
     * Obtiene un ArrayList de monstruos desde el archivo JSON
     * @throws IOException Cuando no se puede encontrar el archivo
     * @throws JsonSyntaxException Cuando el archivo tiene formato incorrecto
     */
    public void setListaMonstruos() throws IOException {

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
                comprobarSintaxis(fr);
            }



            /**h
             * TODO
             * Al tener una sintaxis incorrecta el gson va a explotar
             * Con el catch se puede evitar, pero al escribir algo al archivo se
             * va a sobreescribir
             *
             */
        } catch (JsonIOException e) {
            System.out.println("\n[!] Problema al leer el archivo!\n");
        }
    }

    /**
     * Muestra todos los registros almacenados en el ArrayList listaMonstruos
     * En caso de estar vacio muestra un mensaje
     */
    public void mostrarTodos() {
        if (listaMonstruos != null) {
            if (listaMonstruos.isEmpty()) {
                System.out.println("\n[!] No se encuentran registros.\n");
            } else {
                for (Monstruo m : listaMonstruos) {
                    System.out.println("----- Monstruo -----");
                    System.out.println(m);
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
        System.out.println("ID");
        int id = inputUsuarioNumeros(sc);
        Monstruo monstruo = conseguirMonstruoPorID(id);

        if (monstruo != null) {
            System.out.println("\n" + monstruo + "\n");
            System.out.println("¿Seguro que " + monstruo.getNombre() + " ha sido adoptado? (S|s)");
            char confirmacion = inputUsuarioTexto(sc,false).toLowerCase().charAt(0);

            if (confirmacion == 's') {
                System.out.println("\nAdoptando a " + monstruo.getNombre() + " :)...");
                listaMonstruos.remove(monstruo);
                guardarCambios();
            }

        }

    }

    /**
     * Utiliza conseguirMonstruoPorID para obtener la informacion de un monstruo por codigo.
     * @param sc Scanner utilizado para que el usuario introduzca el ID.
     */
    public void mostrarMonstruoPorID (Scanner sc) {
        System.out.println("\nID");
        int id = inputUsuarioNumeros(sc);

        if (!listaMonstruos.isEmpty()) {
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

        System.out.println("\nNombre (Cancel|cancel para cancelar)");
        String nombre = inputUsuarioTexto(sc,true);

        if (!Pattern.matches("^cancel",nombre.toLowerCase())) {
            int id;

            do {
                System.out.println("\nID");

                id = inputUsuarioNumeros(sc);
                boolean yaExiste = conseguirMonstruoPorID(id) != null;

                if (yaExiste) {
                    System.out.println("\n[!] El ID ya existe!\n");
                }


            } while (conseguirMonstruoPorID(id) != null);

            System.out.println("\nEdad");
            int edad = inputUsuarioNumeros(sc);

            System.out.println("\nEspecie");
            String especie = inputUsuarioTexto(sc,true);

            System.out.println("\nMotivo de rechazo");
            String motivo = inputUsuarioTexto(sc,true);

            listaMonstruos.add(new Monstruo(id,nombre,especie,edad,motivo));

            guardarCambios();
        } else {
            System.out.println("\n[!] Cancelando\n");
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
        System.out.println(monstruo.getInfoCompacta());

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