package Monstruos;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.lang.reflect.Type;

import com.google.gson.reflect.TypeToken;

import com.google.gson.Gson;

public class GestorMonstruos {
    private ArrayList<Monstruo> listaMonstruos = new ArrayList<>();
    private Gson gson = new Gson();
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

}
