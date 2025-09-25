package biblioteca;

public class Main {
    public static void main(String[] args) {
        // Crear la biblioteca
        Biblioteca biblioteca = new Biblioteca("Biblioteca Central");

        // Crear libros
        Libro libro1 = new Libro("Cien años de soledad", "Gabriel García Márquez");
        Libro libro2 = new Libro("Don Quijote de la Mancha", "Miguel de Cervantes");

        // Crear usuarios
        Usuario usuario1 = new Usuario("Andrés", 1);
        Usuario usuario2 = new Usuario("María", 2);

        // Agregar libros y usuarios a la biblioteca
        biblioteca.agregarLibro(libro1);
        biblioteca.agregarLibro(libro2);
        biblioteca.agregarUsuario(usuario1);
        biblioteca.agregarUsuario(usuario2);

        // Mostrar información
        System.out.println("=== Libros en la biblioteca ===");
        biblioteca.mostrarLibros();

        System.out.println("\n=== Usuarios registrados ===");
        biblioteca.mostrarUsuarios();

        // Probar préstamo y devolución
        System.out.println("\n=== Prueba de préstamo ===");
        libro1.prestar();
        libro1.mostrarInformacion();

        System.out.println("\n=== Prueba de devolución ===");
        libro1.devolver();
        libro1.mostrarInformacion();
    }
}
