public class Usuario {  // Clase que representa a un usuario en la biblioteca
    private String nombre;  // Nombre del usuario
    private int prestamos;  // Cantidad de libros que tiene actualmente prestados

    // Constructor que inicializa el usuario con un nombre y sin préstamos activos
    public Usuario(String nombre) {
        this.nombre = nombre;
        this.prestamos = 0;  // Inicialmente, el usuario no tiene préstamos
    }

    // Método getter para obtener el nombre del usuario
    public String getNombre() {
        return nombre;
    }

    // Método setter para modificar el nombre del usuario
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Método getter para obtener la cantidad de préstamos activos del usuario
    public int getPrestamos() {
        return prestamos;
    }

    // Método para aumentar en 1 el número de préstamos del usuario
    public void incrementarPrestamos() {
        this.prestamos++;
    }

    // Método para disminuir en 1 el número de préstamos del usuario (evita valores negativos)
    public void decrementarPrestamos() {
        if (this.prestamos > 0)  // Solo reduce si hay préstamos activos
            this.prestamos--;
    }
}


