package Monstruos;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.lang.reflect.Type;
import java.util.Scanner;
import java.util.regex.Pattern;

import com.google.gson.reflect.TypeToken;

import com.google.gson.Gson;

public class GestorMonstruos {
    private ArrayList<Monstruo> listaMonstruos = new ArrayList<>();
    private final Gson gson = new Gson();
    private final String NOMBRE_ARCHIVO = "monstruos.json";

    private void guardarCambios () {
        try (FileWriter fw = new FileWriter(NOMBRE_ARCHIVO)) {
            System.out.println("\n[!] Guardando cambios...\n");
            gson.toJson(listaMonstruos,fw);
        } catch (RuntimeException | IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Pide retorna y comprueba el texto del usuario modificándolo para que la primera letra sea mayúscula.
     * Comprueba que el input sea de más de 3 carácteres.
     * @param sc Scanner para el input
     * @return String con el nombre y la primera letra mayúscula
     */
    private String inputUsuarioTexto(Scanner sc) {
        StringBuilder nombre = new StringBuilder();

        do {
            if (!nombre.isEmpty()) {
                System.out.println("Debe de tener más de 3 letras");
            }
            System.out.print("# Introduce: ");
            nombre.append(sc.nextLine().toLowerCase());

        } while(!Pattern.matches("[a-z ]{3,}",nombre.toString()));

        nombre.replace(0,1,Character.toString(nombre.charAt(0)).toUpperCase()); // El primer carácter a mayúscula

        return nombre.toString();
    }

    /**
     * Utilizado para pedir input de números
     * @param sc Scanner para pedir input
     * @return int del ID seleccionado
     */
    public int inputUsuarioID(Scanner sc) {
        int id = -1;

        do {
            System.out.print("# Introduce: ");
            try {
                id = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("\n[!] Introduzca un id númerico!.\n");
            }
        } while (id < 0);

        return id;
    }

    /**
     * Obtiene un ArrayList de monstruos desde el archivo JSON
     * @throws IOException Cuando no se puede encontrar el archivo
     */
    public void setListaMonstruos() throws IOException {
        Type tipoLista = new TypeToken<ArrayList<Monstruo>>(){}.getType(); // ????? Copiado de del PDF -> PAG 127 "permite representar el tipo completo de la colección que queremos recuperar"

        try (FileReader fr = new FileReader(NOMBRE_ARCHIVO)) {
            listaMonstruos = gson.fromJson(fr,tipoLista);
        }
    }

    /**
     * Muestra todos los registros almacenados en el ArrayList listaMonstruos
     * En caso de estar vacío muestra un mensaje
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
            System.out.println("\n[!]La lista está vacía!\n");
            return null;
        }
    }

    /**
     * Utiliza conseguirMonstruoPorID para obtener la información de un monstruo por código.
     * @param sc Scanner utilizado para que el usuario introduzca el ID.
     */
    public void mostrarMonstruoPorID (Scanner sc) {
        System.out.println("\nID");
        int id = inputUsuarioID(sc);

        if (id >= 0) {
            Monstruo m = conseguirMonstruoPorID(id);
            if (m != null) {
                System.out.println("\n--- Monstruo seleccionado ----\n");
                System.out.println(m);
            } else {
                System.out.println("\n[!] No han habido coincidencias!\n");
            }
        }
    }

    /**
     * Menú utilizado para registrar un monstruo en el menú principal
     * @param sc Scanner
     */
    public void menuRegistrarMonstruo(Scanner sc) {
        System.out.println("\n--- Registrar un monstruo ---\n");

        System.out.println("\nNombre (Cancel|cancel para cancelar)");
        String nombre = inputUsuarioTexto(sc);

        if (!Pattern.matches("^Cancel",nombre)) {
            int id = 0;

            do {
                System.out.println("\nID");

                //  Sin sc.nextLine el do while se hace dos veces
                //sc.nextLine(); // Hay algun break line escapado por alguna parte, hay que poner un nextline para consumirlo

                id = inputUsuarioID(sc);
                boolean yaExiste = conseguirMonstruoPorID(id) != null;

                if (yaExiste) {
                    System.out.println("\n[!] El ID ya existe!\n");
                }


            } while (conseguirMonstruoPorID(id) != null);

            System.out.println("\nEdad");
            int edad = inputUsuarioID(sc);

            System.out.println("\nEspecie");
            String especie = inputUsuarioTexto(sc);

            System.out.println("\nMotivo de rechazo");
            String motivo = inputUsuarioTexto(sc);

            listaMonstruos.add(new Monstruo(id,nombre,especie,edad,motivo));

            guardarCambios();
        } else {
            System.out.println("\n[!] Cancelando\n");
        }
    }

    /**
     *  Menú para modificarMonstruo, se encarga de mostrar la información,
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

        int opcion = -1;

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

            System.out.print("# Selecciona una opción: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("\n[!] La opción debe ser numérica\n");
            }

            switch (opcion) {

                case OP_ID -> {
                    System.out.println("\nID: " + monstruo.getId() + "\n");
                    System.out.print("# Introduce un nuevo ID: ");

                    try {
                        int id = Integer.parseInt(sc.nextLine());

                        if (conseguirMonstruoPorID(id) == null) { // Para comprobar que no haya otro monstruo con el mismo id
                            monstruo.setId(id);
                        } else {
                            System.out.println("\n[!] Ya existe un registro con ese código!\n");
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("\n[!] Introduce un ID numérico!\n");
                    }

                    System.out.println("\nNuevo ID: " + monstruo.getId());

                }

                case OP_NOMBRE -> {
                    System.out.println("\nNombre:" + monstruo.getNombre() + "\n");
                    System.out.println("Nuevo nombre");
                    monstruo.setNombre(inputUsuarioTexto(sc));

                    System.out.println("\nNuevo nombre: " + monstruo.getNombre() + "\n");
                }

                case OP_ESPECIE -> {
                    System.out.println("\nEspecie: " + monstruo.getEspecie() + "\n");
                    System.out.print("#Introduce la nueva especie: ");

                    monstruo.setEspecie(inputUsuarioTexto(sc));

                    System.out.println("\nNueva especie: " + monstruo.getEspecie() + "\n");
                }

                case OP_EDAD -> {
                    System.out.println("\nEdad: " + monstruo.getEdad() + "\n");
                    System.out.print("# Introduce la nueva edad: ");

                    try {
                        int edad = Integer.parseInt(sc.nextLine());
                        monstruo.setEdad(edad);
                    } catch (NumberFormatException e) {
                        System.out.println("\n[!] Introduzca un valor numérico\n");
                    }
                }

                case OP_RECHAZO -> {
                    System.out.println("\nMotivo de rechazo: " + monstruo.getMotivoRechazo() + "\n");
                    System.out.print("# Introduce el nuevo motivo: ");

                    monstruo.setMotivoRechazo(inputUsuarioTexto(sc));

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
     * Clase principal para la modificación del monstruo
     * Utiliza menuModMonstruo para menú y gestión
     * @param sc Scanner para Input
     */
    public void modificarMonstruo (Scanner sc) {
        System.out.println("\nID");
        int id = inputUsuarioID(sc);

        if (id >= 0) {
            Monstruo m = conseguirMonstruoPorID(id);

            if (m != null) {
                menuModMonstruo(sc,m);
            } else {
                System.out.println("\n[!] No se ha encontrado el monstruo!\n");
            }

        }
    }

}
