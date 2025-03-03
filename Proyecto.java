import java.util.InputMismatchException;
import java.util.Scanner;

public class Proyecto {
    public static void main(String[] args) {
        // Se crea una instancia de la biblioteca que manejará los libros y usuarios
        Biblioteca biblioteca = new Biblioteca();
        // Se crea una instancia del catálogo para consultar libros disponibles
        Catalogo catalogo = new Catalogo(biblioteca);

        // Se registran libros en la biblioteca con título, autor y número de ejemplares
        biblioteca.registrarLibro("Harry Potter", "Rowling", 3);
        biblioteca.registrarLibro("1984", "George Orwell", 4);
        biblioteca.registrarLibro("El Principito", "Antoine de Saint-Exupéry", 5);
        biblioteca.registrarLibro("El Hobbit", "J.R.R. Tolkien", 2);
        biblioteca.registrarLibro("Hunger Games", "Suzanne Collins", 2);
        biblioteca.registrarLibro("Atracción Gravitacional", "Desconocido", 1);

        // Se crea un objeto Scanner para leer la entrada del usuario
        Scanner scanner = new Scanner(System.in);
        int rol = -1;

        // Bucle principal para seleccionar el rol del usuario
        do {
            try {
                System.out.println("=== Seleccione el rol ===");
                System.out.println("1. Bibliotecario");
                System.out.println("2. Usuario");
                System.out.println("0. Salir");
                System.out.print("Ingrese su opción: ");
                rol = scanner.nextInt();
                scanner.nextLine(); // Consumir salto de línea

                switch (rol) {
                    case 1: // Menú para Bibliotecario
                        int opcionBiblio = -1;
                        do {
                            try {
                                System.out.println("\n=== Menú Bibliotecario ===");
                                System.out.println("1. Registrar Libro");
                                System.out.println("2. Consultar Libros (Reporte completo)");
                                System.out.println("3. Modificar Libro");
                                System.out.println("4. Eliminar Libro");
                                System.out.println("5. Registrar Usuario");
                                System.out.println("6. Consultar Usuarios (Reporte completo)");
                                System.out.println("7. Modificar Usuario");
                                System.out.println("8. Eliminar Usuario");
                                System.out.println("9. Generar Reporte Completo");
                                System.out.println("10. Ver Libros Disponibles (Catálogo)");
                                System.out.println("11. Consultar Libro por Título (Catálogo)");
                                System.out.println("0. Volver al menú de roles");
                                System.out.print("Seleccione una opción: ");
                                opcionBiblio = scanner.nextInt();
                                scanner.nextLine();

                                switch (opcionBiblio) {
                                    case 1: // Registrar un nuevo libro
                                        System.out.print("Ingrese el título del libro: ");
                                        String titulo = scanner.nextLine();
                                        System.out.print("Ingrese el autor: ");
                                        String autor = scanner.nextLine();
                                        System.out.print("Ingrese el número de ejemplares: ");
                                        int ejemplares = scanner.nextInt();
                                        scanner.nextLine();
                                        biblioteca.registrarLibro(titulo, autor, ejemplares);
                                        break;
                                    case 2: // Mostrar todos los libros registrados
                                        System.out.println("Reporte de Libros:");
                                        biblioteca.generarReporte();
                                        break;
                                    case 3: // Modificar datos de un libro existente
                                        System.out.print("Ingrese el título del libro a modificar: ");
                                        String titMod = scanner.nextLine();
                                        if (biblioteca.getLibros().containsKey(titMod)) {
                                            System.out.print("Ingrese el nuevo autor: ");
                                            String nuevoAutor = scanner.nextLine();
                                            System.out.print("Ingrese el nuevo número de ejemplares: ");
                                            int nuevosEjemplares = scanner.nextInt();
                                            scanner.nextLine();
                                            biblioteca.modificarLibro(titMod, nuevoAutor, nuevosEjemplares);
                                        } else {
                                            System.out.println("Libro no encontrado.");
                                        }
                                        break;
                                    case 4: // Eliminar un libro
                                        System.out.print("Ingrese el título del libro a eliminar: ");
                                        String titEli = scanner.nextLine();
                                        biblioteca.eliminarLibro(titEli);
                                        break;
                                    case 5: // Registrar un nuevo usuario
                                        System.out.print("Ingrese el nombre del usuario: ");
                                        String nombreUsuario = scanner.nextLine();
                                        biblioteca.registrarUsuario(nombreUsuario);
                                        break;
                                    case 6: // Mostrar todos los usuarios registrados
                                        System.out.println("Reporte de Usuarios:");
                                        biblioteca.generarReporte();
                                        break;
                                    case 7: // Modificar datos de un usuario
                                        System.out.print("Ingrese el nombre del usuario a modificar: ");
                                        String nomAntiguo = scanner.nextLine();
                                        if (biblioteca.getUsuarios().containsKey(nomAntiguo)) {
                                            System.out.print("Ingrese el nuevo nombre: ");
                                            String nomNuevo = scanner.nextLine();
                                            biblioteca.modificarUsuario(nomAntiguo, nomNuevo);
                                        } else {
                                            System.out.println("Usuario no encontrado.");
                                        }
                                        break;
                                    case 8: // Eliminar un usuario
                                        System.out.print("Ingrese el nombre del usuario a eliminar: ");
                                        String usuEli = scanner.nextLine();
                                        biblioteca.eliminarUsuario(usuEli);
                                        break;
                                    case 9: // Generar un reporte general
                                        biblioteca.generarReporte();
                                        break;
                                    case 10: // Ver libros disponibles
                                        catalogo.verLibrosDisponibles();
                                        break;
                                    case 11: // Buscar un libro por título
                                        System.out.print("Ingrese el título del libro a consultar: ");
                                        String titConsulta = scanner.nextLine();
                                        catalogo.consultarLibroPorTitulo(titConsulta);
                                        break;
                                    case 0: // Volver al menú principal
                                        System.out.println("Regresando al menú de roles...");
                                        break;
                                    default:
                                        System.out.println("Opción no válida. Intente nuevamente.");
                                }
                            } catch (InputMismatchException ime) {
                                System.out.println("Entrada inválida. Por favor, ingrese un número.");
                                scanner.nextLine(); // Limpiar buffer
                            } catch (Exception e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                        } while (opcionBiblio != 0);
                        break;
                    case 2: // Menú para Usuario
                        System.out.print("Ingrese su nombre de usuario: ");
                        String usuarioActual = scanner.nextLine();
                        if (!biblioteca.getUsuarios().containsKey(usuarioActual)) {
                            biblioteca.registrarUsuario(usuarioActual);
                        }
                        int opcionUsuario = -1;
                        do {
                            try {
                                System.out.println("\n=== Menú Usuario ===");
                                System.out.println("1. Pedir Préstamo");
                                System.out.println("2. Consultar Mis Préstamos");
                                System.out.println("3. Devolver Préstamo");
                                System.out.println("0. Volver a Inicio");
                                System.out.print("Seleccione una opción: ");
                                opcionUsuario = scanner.nextInt();
                                scanner.nextLine();

                                switch (opcionUsuario) {
                                    case 1: // Pedir un préstamo de libro
                                        System.out.println("=== Libros Disponibles ===");
                                        catalogo.verLibrosDisponibles();
                                        System.out.print("Ingrese el título del libro a prestar: ");
                                        String libroPrestamo = scanner.nextLine();
                                        biblioteca.registrarPrestamo(usuarioActual, libroPrestamo);
                                        break;
                                    case 2: // Consultar préstamos activos
                                        System.out.println("=== Mis Préstamos ===");
                                        boolean encontrado = false;
                                        for (Prestamo prestamo : biblioteca.getPrestamos()) {
                                            if (prestamo.getUsuario().getNombre().equals(usuarioActual)) {
                                                System.out.println("Libro: " + prestamo.getLibro().getTitulo());
                                                encontrado = true;
                                            }
                                        }
                                        if (!encontrado) {
                                            System.out.println("No tienes préstamos activos.");
                                        }
                                        break;
                                    case 3: // Devolver un préstamo
                                        System.out.print("Ingrese el título del libro a devolver: ");
                                        String libroAEliminar = scanner.nextLine();
                                        biblioteca.DevolverPrestamo(usuarioActual, libroAEliminar);
                                        break;
                                    case 0: // Volver al menú principal
                                        System.out.println("Regresando al menú...");
                                        break;
                                    default:
                                        System.out.println("Opción no válida. Intente nuevamente.");
                                }
                            } catch (InputMismatchException ime) {
                                System.out.println("Entrada inválida. Por favor, ingrese un número.");
                                scanner.nextLine(); // Limpiar buffer
                            } catch (Exception e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                        } while (opcionUsuario != 0);
                        break;
                    case 0: // Salir del programa
                        System.out.println("Saliendo del programa...");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente nuevamente.");
                }
            } catch (InputMismatchException ime) {
                System.out.println("Entrada inválida.");
                scanner.nextLine();
            }
        } while (rol != 0);
        scanner.close();
    }
}





