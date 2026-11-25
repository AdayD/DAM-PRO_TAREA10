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

    public ArrayList<Monstruo> getListaMonstruos() {
        return listaMonstruos;
    }

    public void leerJSON() throws IOException {
        Type tipoLista = new TypeToken<ArrayList<Monstruo>>(){}.getType(); // ????? Copiado de del PDF -> PAG 127 "permite representar el tipo completo de la colección que queremos recuperar"

        try (FileReader fr = new FileReader(NOMBRE_ARCHIVO)) {
            ArrayList<Monstruo> monstruos = gson.fromJson(fr,tipoLista);

            if (monstruos != null) {
                for (Monstruo m : monstruos) {
                    System.out.println(m.getNombre());
                }
            }
        } catch (IOException e) {
            System.out.println("Explotó");
        }

    }

}
