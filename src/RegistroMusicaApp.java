import java.util.Scanner;

public class RegistroMusicaApp {
    private static RegistroManager manager = new RegistroManager();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Inicializa algunos datos de ejemplo
        inicializarDatos();

        int opcion;
        do {
            mostrarMenu();
            opcion = leerOpcion();

            switch (opcion) {
                case 1:
                    agregarNuevaCancion();
                    break;
                case 2:
                    manager.mostrarTodasLasCanciones();
                    break;
                case 3:
                    buscarCancion();
                    break;
                case 4:
                    System.out.println("Total de canciones registradas: " + manager.getTotalCanciones());
                    break;
                case 0:
                    System.out.println("¡Gracias por usar el Sistema de Registro de Música! 🎧");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
            System.out.println(); // Salto de línea para mejor lectura
        } while (opcion != 0);
    }

    // --- Métodos de Ayuda para la Interfaz (UI) ---

    private static void mostrarMenu() {
        System.out.println("==========================================");
        System.out.println("       SOFTWARE DE REGISTRO MUSICAL ");
        System.out.println("==========================================");
        System.out.println("1. Agregar nueva canción");
        System.out.println("2. Mostrar todas las canciones (Ordenado)");
        System.out.println("3. Buscar canción por título");
        System.out.println("4. Mostrar total de canciones");
        System.out.println("0. Salir");
        System.out.println("==========================================");
        System.out.print("Seleccione una opción: ");
    }

    private static int leerOpcion() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1; // Opción inválida
        }
    }

    private static void agregarNuevaCancion() {
        System.out.print("Ingrese el título de la canción: ");
        String titulo = scanner.nextLine();

        // Comprobar si ya existe antes de pedir más datos
        if (manager.buscarCancionPorTitulo(titulo) != null) {
            System.out.println("⚠ ERROR: La canción con el título '" + titulo + "' ya está registrada.");
            return;
        }

        System.out.print("Ingrese el artista: ");
        String artista = scanner.nextLine();

        int anio = 0;
        boolean anioValido = false;
        while (!anioValido) {
            System.out.print("Ingrese el año de lanzamiento: ");
            try {
                anio = Integer.parseInt(scanner.nextLine());
                anioValido = true;
            } catch (NumberFormatException e) {
                System.out.println(" ERROR: Por favor, ingrese un año válido (número entero).");
            }
        }

        Cancion nuevaCancion = new Cancion(titulo, artista, anio);
        if (manager.agregarCancion(nuevaCancion)) {
            System.out.println(" Canción agregada con éxito.");
        }
    }

    private static void buscarCancion() {
        System.out.print("Ingrese el título de la canción a buscar: ");
        String titulo = scanner.nextLine();

        Cancion encontrada = manager.buscarCancionPorTitulo(titulo);

        if (encontrada != null) {
            System.out.println("\n--- 🔍 Canción Encontrada ---");
            System.out.println(encontrada);
            System.out.println("-----------------------------");
        } else {
            System.out.println(" ERROR: La canción con el título '" + titulo + "' no se encontró en el registro.");
        }
    }

    // Inicializa algunos datos para no tener que ingresarlos manualmente cada vez
    private static void inicializarDatos() {
        manager.agregarCancion(new Cancion("Stairway To Heaven", "Led Zeppelin", 1971));
        manager.agregarCancion(new Cancion("Bohemian Rhapsody", "Queen", 1975));
        manager.agregarCancion(new Cancion("Smells Like Teen Spirit", "Nirvana", 1991));
        manager.agregarCancion(new Cancion("Hotel California", "Eagles", 1976));
        manager.agregarCancion(new Cancion("Sweet Child O' Mine", "Guns N' Roses", 1987));
        System.out.println("Sistema inicializado con 5 canciones de ejemplo.");
    }
}