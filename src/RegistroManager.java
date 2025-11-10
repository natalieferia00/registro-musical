import java.util.Map;
import java.util.TreeMap;

public class RegistroManager {
    // TreeMap: Key = Título de la Canción (String), Value = Objeto Cancion
    // Esto garantiza que el registro esté ordenado alfabéticamente por título.
    private Map<String, Cancion> registro;

    public RegistroManager() {
        // Inicializa el TreeMap
        this.registro = new TreeMap<>();
    }

    /**
     * Agrega una nueva canción al registro.
     * @param cancion El objeto Cancion a agregar.
     * @return true si se agregó con éxito, false si la canción ya existía.
     */
    public boolean agregarCancion(Cancion cancion) {
        if (registro.containsKey(cancion.getTitulo())) {
            return false; // La canción ya existe
        }
        registro.put(cancion.getTitulo(), cancion);
        return true;
    }

    /**
     * Muestra todas las canciones en orden (gracias al TreeMap).
     */
    public void mostrarTodasLasCanciones() {
        if (registro.isEmpty()) {
            System.out.println("El registro de música está vacío.");
            return;
        }

        System.out.println("\n---  LISTADO COMPLETO (Ordenado por Título)  ---");
        for (Cancion cancion : registro.values()) {
            System.out.println(cancion);
        }
        System.out.println("-----------------------------------------------------");
    }

    /**
     * Busca una canción por su título.
     * @param titulo El título a buscar.
     * @return El objeto Cancion si se encuentra, o null si no existe.
     */
    public Cancion buscarCancionPorTitulo(String titulo) {
        return registro.get(titulo);
    }

    /**
     * Muestra el número total de canciones registradas.
     */
    public int getTotalCanciones() {
        return registro.size();
    }
}