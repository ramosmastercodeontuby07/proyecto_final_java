import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Biblioteca {  // Clase que gestiona los libros, usuarios y préstamos de una biblioteca
    private Map<String, Libro> libros;  // Mapa para almacenar libros (clave: título, valor: objeto Libro)
    private Map<String, Usuario> usuarios;  // Mapa para almacenar usuarios (clave: nombre, valor: objeto Usuario)
    private ArrayList<Prestamo> prestamos;  // Lista para almacenar los préstamos activos

    // Constructor que inicializa las estructuras de datos
    public Biblioteca() {
        libros = new HashMap<>();
        usuarios = new HashMap<>();
        prestamos = new ArrayList<>();
    }

    

    // Métodos Getters y Setters para acceder y modificar los atributos de la biblioteca
    public Map<String, Libro> getLibros() {
        return libros;
    }

    public void setLibros(Map<String, Libro> libros) {
        this.libros = libros;
    }

    public Map<String, Usuario> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(Map<String, Usuario> usuarios) {
        this.usuarios = usuarios;
    }

    public ArrayList<Prestamo> getPrestamos() {
        return prestamos;
    }

    public void setPrestamos(ArrayList<Prestamo> prestamos) {
        this.prestamos = prestamos;
    }

    // Métodos de validación para verificar si un libro o usuario está registrado en la biblioteca
    public boolean contieneLibro(String titulo) {
        return libros.containsKey(titulo);
    }

    public boolean contieneUsuario(String nombre) {
        return usuarios.containsKey(nombre);
    }

    // Método para registrar un nuevo libro en la biblioteca
    public void registrarLibro(String titulo, String autor, int ejemplares) {
        if (libros.containsKey(titulo)) {
            System.out.println("El libro ya está registrado.");
        } else {
            libros.put(titulo, new Libro(titulo, autor, ejemplares));
            System.out.println("Libro registrado correctamente.");
        }
    }

    // Método para registrar un nuevo usuario en la biblioteca
    public void registrarUsuario(String nombre) {
        if (usuarios.containsKey(nombre)) {
            System.out.println("El usuario ya está registrado.");
        } else {
            usuarios.put(nombre, new Usuario(nombre));
            System.out.println("Usuario registrado correctamente.");
        }
    }

    // Método para registrar un préstamo de un libro a un usuario
    public void registrarPrestamo(String nombreUsuario, String tituloLibro) {
        if (!usuarios.containsKey(nombreUsuario)) {
            System.out.println("Usuario no registrado.");
            return;
        }
        if (!libros.containsKey(tituloLibro)) {
            System.out.println("Libro no registrado.");
            return;
        }

        Usuario usuario = usuarios.get(nombreUsuario);
        Libro libro = libros.get(tituloLibro);

        // Verifica si el usuario ya tiene prestado este libro
        for (Prestamo prestamo : prestamos) {
            if (prestamo.getUsuario().getNombre().equals(nombreUsuario) &&
                prestamo.getLibro().getTitulo().equals(tituloLibro)) {
                System.out.println("El usuario ya tiene este libro prestado.");
                return;
            }
        }

        // Verifica si el usuario ha alcanzado el límite de préstamos
        if (usuario.getPrestamos() >= 2) {
            System.out.println("El usuario ya tiene el máximo de préstamos permitidos.");
            return;
        }
        // Verifica si hay ejemplares disponibles del libro
        if (libro.getEjemplares() <= 0) {
            System.out.println("No hay ejemplares disponibles del libro.");
            return;
        }

        // Registra el préstamo
        usuario.incrementarPrestamos();
        libro.setEjemplares(libro.getEjemplares() - 1);
        prestamos.add(new Prestamo(usuario, libro));
        System.out.println("Préstamo registrado correctamente.");
    }

    // Método para modificar la información de un libro existente
    public void modificarLibro(String titulo, String nuevoAutor, int nuevosEjemplares) {
        if (libros.containsKey(titulo)) {
            Libro libro = libros.get(titulo);
            libro.setAutor(nuevoAutor);
            libro.setEjemplares(nuevosEjemplares);
            System.out.println("Libro modificado correctamente.");
        } else {
            System.out.println("Libro no encontrado.");
        }
    }

    // Método para modificar el nombre de un usuario
    public void modificarUsuario(String nombreAntiguo, String nuevoNombre) {
        if (usuarios.containsKey(nombreAntiguo)) {
            Usuario usuario = usuarios.get(nombreAntiguo);
            usuario.setNombre(nuevoNombre);
            usuarios.remove(nombreAntiguo);
            usuarios.put(nuevoNombre, usuario);
            System.out.println("Usuario modificado correctamente.");
        } else {
            System.out.println("Usuario no encontrado.");
        }
    }

    // Método para eliminar un libro de la biblioteca
    public void eliminarLibro(String titulo) {
        if (libros.containsKey(titulo)) {
            libros.remove(titulo);
            System.out.println("Libro eliminado correctamente.");
        } else {
            System.out.println("Libro no encontrado.");
        }
    }

    // Método para eliminar un usuario de la biblioteca
    public void eliminarUsuario(String nombre) {
        if (usuarios.containsKey(nombre)) {
            usuarios.remove(nombre);
            System.out.println("Usuario eliminado correctamente.");
        } else {
            System.out.println("Usuario no encontrado.");
        }
    }

    // Método para eliminar un préstamo de la lista
    public void eliminarPrestamo(String nombreUsuario, String tituloLibro) {
        Prestamo prestamoAEliminar = null;
        
        // Busca el préstamo en la lista
        for (Prestamo prestamo : prestamos) {
            if (prestamo.getUsuario().getNombre().equals(nombreUsuario) &&
                prestamo.getLibro().getTitulo().equals(tituloLibro)) {
                prestamoAEliminar = prestamo;
                break;
            }
        }

        // Si se encuentra el préstamo, lo elimina y actualiza los datos
        if (prestamoAEliminar != null) {
            prestamos.remove(prestamoAEliminar);
            prestamoAEliminar.getUsuario().decrementarPrestamos();
            prestamoAEliminar.getLibro().setEjemplares(prestamoAEliminar.getLibro().getEjemplares() + 1);
            System.out.println("Préstamo eliminado correctamente.");
        } else {
            System.out.println("Préstamo no encontrado.");
        }
    }

    // Método para generar un reporte del estado actual de la biblioteca
    public void generarReporte() {
        System.out.println("=== Estado de la Biblioteca ===");
        
        // Muestra la lista de libros
        System.out.println("Libros (" + libros.size() + "):");
        for (Libro libro : libros.values()) {
            System.out.println("Título: " + libro.getTitulo() + ", Autor: " + libro.getAutor() +
                               ", Ejemplares disponibles: " + libro.getEjemplares());
        }

        // Muestra la lista de usuarios
        System.out.println("\nUsuarios (" + usuarios.size() + "):");
        for (Usuario usuario : usuarios.values()) {
            System.out.println("Nombre: " + usuario.getNombre() + ", Préstamos activos: " + usuario.getPrestamos());
        }

        // Muestra la lista de préstamos
        System.out.println("\nPréstamos (" + prestamos.size() + "):");
        for (Prestamo prestamo : prestamos) {
            System.out.println("Usuario: " + prestamo.getUsuario().getNombre() +
                               ", Libro: " + prestamo.getLibro().getTitulo());
        }

        System.out.println("===============================");
    }

    // Método sin implementar para devolver un préstamo
    public void DevolverPrestamo(String usuarioActual, String libroAEliminar) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'DevolverPrestamo'");
    }
}



