public class Prestamo {  // Clase que representa un préstamo de un libro a un usuario
    private Usuario usuario;  // Usuario que realiza el préstamo
    private Libro libro;  // Libro que se presta

    // Constructor que inicializa un préstamo con un usuario y un libro
    public Prestamo(Usuario usuario, Libro libro) {
        this.usuario = usuario;
        this.libro = libro;
    }

    // Método getter para obtener el usuario que realizó el préstamo
    public Usuario getUsuario() {
        return usuario;
    }

    // Método getter para obtener el libro que fue prestado
    public Libro getLibro() {
        return libro;
    }
}

        


