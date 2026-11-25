import Monstruos.GestorMonstruos;

import java.io.IOException;
import java.util.Scanner;

public class RefugioMain {
    private final Scanner sc = new Scanner(System.in);
    private GestorMonstruos gm = new GestorMonstruos();

    /**
     * Menú principal de la aplicación.
     * Utiliza los métodos:
     *
     */
    void menu () {
        int opcion = -1;

        final int REG_MONS = 1;
        final int VER_TODOS_MONS = 2;
        final int BUSCAR_ID_MONS = 3;
        final int MOD_MONS = 4;
        final int ADOPTAR_MONS = 5;
        final int SALIR = 0;

        do {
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
            } catch (NumberFormatException e) {
                System.out.println("\n[!] Introduzca números!\n");
            } finally {
                if (opcion < 0 || opcion > 5) {
                    System.out.println("\n[!] Opción no válida.\n");
                }
            }

            switch (opcion) {
                case REG_MONS -> System.out.println("yay");
                case VER_TODOS_MONS -> {
                    try {
                        gm.leerJSON();
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
                case BUSCAR_ID_MONS -> System.out.println("yay");
                case MOD_MONS -> System.out.println("yay");
                case ADOPTAR_MONS -> System.out.println("yay");
                case SALIR -> System.out.println("Saliendo...");
            }

        } while (opcion != 0);

    }

    void main () {
        menu();
    }
}
