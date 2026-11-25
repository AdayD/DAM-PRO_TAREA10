import com.google.gson.Gson;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class RefugioMain {

    void main() {
        try (FileReader fr = new FileReader("monstruos.json")) {
            System.out.println(fr.readAllAsString());

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
