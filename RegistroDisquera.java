import java.util.ArrayList;
import java.util.List;

public class RegistroDisquera {

    public static RegistroDisquera instance = null;

    private List<String> artistas;

    private RegistroDisquera() {
        artistas = new ArrayList<>();
    }

    public static RegistroDisquera getInstance() {
        if (instance == null) {
            instance = new RegistroDisquera();
        }
        return instance;
    }

    public void registrarArtista(String nombre) {
        artistas.add(nombre);
    }

    public void mostrarArtistas() {
        System.out.println("//ARTISTAS REGISTRADOS: ");
        for (String artista : artistas) {
            System.out.println("- " + artista);
        }
    }
}