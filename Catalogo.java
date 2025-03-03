public class Catalogo {  // Clase que representa el catálogo de libros de una biblioteca
    private Biblioteca biblioteca; // Referencia a un objeto de tipo Biblioteca

    // Constructor que recibe una biblioteca y la asigna a la variable de instancia
    public Catalogo(Biblioteca biblioteca) {
        this.biblioteca = biblioteca;
    }

    // Método para mostrar los libros que tienen ejemplares disponibles
    public void verLibrosDisponibles() {
        System.out.println("=== Libros Disponibles ===");
        boolean hayDisponibles = false; // Variable para verificar si hay libros disponibles

        // Itera sobre todos los libros de la biblioteca
        for (Libro libro : biblioteca.getLibros().values()) {
            if (libro.getEjemplares() > 0) { // Verifica si el libro tiene ejemplares disponibles
                System.out.println("Título: " + libro.getTitulo() + ", Ejemplares: " + libro.getEjemplares());
                hayDisponibles = true; // Marca que hay al menos un libro disponible
            }
        }

        // Si no hay libros disponibles, muestra un mensaje
        if (!hayDisponibles) {
            System.out.println("No hay libros disponibles en este momento.");
        }

        System.out.println("==========================");
    }

    // Método para consultar un libro por su título y mostrar su información completa
    public void consultarLibroPorTitulo(String titulo) {
        // Verifica si el libro con el título dado existe en la biblioteca
        if (biblioteca.getLibros().containsKey(titulo)) {
            Libro libro = biblioteca.getLibros().get(titulo); // Obtiene el libro correspondiente

            // Muestra los detalles del libro encontrado
            System.out.println("=== Detalle del Libro ===");
            System.out.println("Título: " + libro.getTitulo());
            System.out.println("Autor: " + libro.getAutor());
            System.out.println("Ejemplares disponibles: " + libro.getEjemplares());
            System.out.println("=========================");
        } else {
            // Mensaje si el libro no está en el catálogo
            System.out.println("El libro con título '" + titulo + "' no se encuentra en el catálogo.");
        }
    }
}

