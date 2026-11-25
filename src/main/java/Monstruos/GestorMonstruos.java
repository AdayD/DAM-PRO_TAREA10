package Monstruos;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.lang.reflect.Type;
import java.util.Scanner;

import com.google.gson.reflect.TypeToken;

import com.google.gson.Gson;

public class GestorMonstruos {
    private ArrayList<Monstruo> listaMonstruos = new ArrayList<>();
    private final Gson gson = new Gson();
    private final String NOMBRE_ARCHIVO = "monstruos.json";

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
     * Utilizado para pedir input de números
     * @param sc Scanner para pedir input
     * @return ID
     */
    public int inputOpcionID(Scanner sc) {
        int id = -1;

        do {
            System.out.print("\n# Introduzca un ID: ");
            try {
                id = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("\n[!] Introduzca un id númerico!.\n");
            }
        } while (id < 0);

        return id;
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

            while ((cont < listaMonstruos.size()) && recorrido.getId() != id) {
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
        int id = inputOpcionID(sc);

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

    private void menuModMonstruo(Scanner sc, Monstruo monstruo) {
        System.out.println(monstruo.getInfoCompacta());

        final int OP_ID = 1;
        final int OP_NOMBRE = 2;
        final int OP_ESPECIE = 3;
        final int OP_EDAD = 4;
        final int OP_RECHAZO = 5;
        final int SALIR = 0;

        int opcion = -1;

        do {
            System.out.println("""
                        \nOpciones
                    1.- ID
                    2.- Nombre
                    3.- Especie
                    4.- Edad
                    5.- Motivo Rechazo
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
                    System.out.print("Introduce un nuevo ID: ");

                    try {
                        monstruo.setId(Integer.parseInt(sc.nextLine()));
                    } catch (NumberFormatException e) {
                        System.out.println("\n [!] Introduce un ID numérico!\n");
                    }

                    System.out.println("\nNuevo ID: " + monstruo.getId());

                }
                case OP_NOMBRE -> System.out.println("B");
                case OP_ESPECIE -> System.out.println("C");
                case OP_EDAD -> System.out.println("D");
                case OP_RECHAZO -> System.out.println("E");
            }

        } while (opcion < SALIR || opcion > OP_RECHAZO);
    }

    public void modificarMonstruo (Scanner sc) {
        int id = inputOpcionID(sc);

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
