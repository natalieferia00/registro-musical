import java.util.HashMap;
import java.util.Map; // Usar la interfaz Map es común

public class SongMap {
    public static void main(String[] args){

        // Usamos genéricos <String, String> para mayor seguridad y claridad
        Map<String, String> map = new HashMap<>();

        map.put("Satisfaction", "The rolling stone"); // Nota: el valor es "The rolling stone"
        map.put("Stairway To Heaven", "Led Zeppelin");
        map.put("Bohemian Rhapsody", "Queen");
        map.put("(I Can't Get No) Satisfaction", "The Rolling Stones"); // Clave diferente a "Satisfaction"
        map.put("Smells Like Teen Spirit", "Nirvana");
        map.put("Hotel California", "Eagles");
        map.put("Sweet Child O' Mine", "Guns N' Roses");

        // El primer System.out.println() imprime una línea vacía
        System.out.println();
        // Imprime el mapa completo (conjunto de entradas clave=valor)
        System.out.println(map);

        //replace a HashMap value with existing mapping
        String artistName =(String) map.replace("yesterday", "the beatles");
        System.out.println(artistName);
        System.out.println(map);

    }
}