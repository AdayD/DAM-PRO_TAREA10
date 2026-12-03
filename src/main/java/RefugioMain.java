import Monstruos.GestorMonstruos;

import java.io.IOException;
import java.util.Scanner;

public class RefugioMain {
    private final Scanner sc = new Scanner(System.in);
    private final GestorMonstruos gm = new GestorMonstruos();

    /**
     * Menú principal de la aplicación.
     * Utiliza los métodos:
     *
     */
    void menu () {
        final int REG_MONS = 1;
        final int VER_TODOS_MONS = 2;
        final int BUSCAR_ID_MONS = 3;
        final int MOD_MONS = 4;
        final int ADOPTAR_MONS = 5;
        final int SALIR = 0;
        int opcion;

        do {
            opcion = - 1;

            System.out.println("""
                \nREFUGIO DE MONSTRUOS INCOMPRENDIDOS
                
                1. Registrar nuevo monstruo
                2. Mostrar todos los monstruos
                3. Buscar monstruo por ID
                4. Modificar monstruo
                5. Adoptar monstruo
                0. Salir
                """);
            System.out.print("# Selecciona una opción: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());

                switch (opcion) {
                    case REG_MONS -> gm.menuRegistrarMonstruo(sc);
                    case VER_TODOS_MONS -> gm.mostrarTodos(false);
                    case BUSCAR_ID_MONS -> gm.mostrarMonstruoPorID(sc);
                    case MOD_MONS -> gm.modificarMonstruo(sc);
                    case ADOPTAR_MONS -> gm.adoptarMonstruo(sc);
                    case SALIR -> System.out.println("\nSaliendo...");
                    default -> System.out.println("\n[!] La opcion no existe! \n");
                }

            } catch (NumberFormatException e) {
                System.out.println("\n[!] Introduzca números!\n");
            }

        } while (opcion != 0);
    }

    void main () {
        boolean archivoValido;

        try {
            archivoValido = gm.setListaMonstruos();
        } catch (IOException e) {
            archivoValido = true; // Si el archivo no existe, es valido. Se crea uno nuevo.
            System.out.println("\n[!] El archivo [monstruos.json] no existe! Se creara uno nuevo");
            System.out.println("Puede realizar sus cambios y una vez guarde y salga del programa se creara\n");
        }

        if (archivoValido) {
            menu();
        }
    }
}
