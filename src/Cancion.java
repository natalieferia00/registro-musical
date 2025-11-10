public class Cancion {
    // Campos (atributos) de la canción
    private String titulo;
    private String artista;
    private int anioLanzamiento;

    // Constructor para inicializar una canción
    public Cancion(String titulo, String artista, int anioLanzamiento) {
        this.titulo = titulo;
        this.artista = artista;
        this.anioLanzamiento = anioLanzamiento;
    }

    // Métodos Getters (para acceder a los datos)
    public String getTitulo() {
        return titulo;
    }

    public String getArtista() {
        return artista;
    }

    public int getAnioLanzamiento() {
        return anioLanzamiento;
    }

    // Método toString() para una representación legible del objeto
    @Override
    public String toString() {
        return "Título: " + titulo + " | Artista: " + artista + " | Año: " + anioLanzamiento;
    }
}