public class Libro {  // Clase que representa un libro en la biblioteca
    private String titulo;  // Título del libro
    private String autor;  // Autor del libro
    private int ejemplares;  // Número de ejemplares disponibles en la biblioteca

    // Constructor que inicializa un libro con su título, autor y cantidad de ejemplares disponibles
    public Libro(String titulo, String autor, int ejemplares) {
        this.titulo = titulo;
        this.autor = autor;
        this.ejemplares = ejemplares;
    }

    // Método getter para obtener el título del libro
    public String getTitulo() {
        return titulo;
    }

    // Método getter para obtener el autor del libro
    public String getAutor() {
        return autor;
    }

    // Método setter para modificar el autor del libro
    public void setAutor(String autor) {
        this.autor = autor;
    }

    // Método getter para obtener la cantidad de ejemplares disponibles
    public int getEjemplares() {
        return ejemplares;
    }

    // Método setter para modificar la cantidad de ejemplares disponibles
    public void setEjemplares(int ejemplares) {
        this.ejemplares = ejemplares;
    }
}


