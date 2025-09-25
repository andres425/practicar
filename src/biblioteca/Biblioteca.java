package biblioteca;

import java.util.ArrayList;

public class Biblioteca {
    private String nombre;
    private ArrayList<Libro> libros ;
    private ArrayList<Usuario> usuarios ;

 public Biblioteca() {
        this.nombre = "";
        this.libros = new ArrayList<>();
        this.usuarios = new ArrayList<>();
    }

    // Constructor con nombre
    public Biblioteca(String nombre) {
        this.nombre = nombre;
        this.libros = new ArrayList<>();
        this.usuarios = new ArrayList<>();
    }

    // Getter y Setter de nombre
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()) {
            this.nombre = nombre;
        } else {
            System.out.println("El nombre de la biblioteca no puede estar vacío.");
        }
    }

    // Métodos para manejar libros
    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    public void mostrarLibros() {
        if (libros.isEmpty()) {
            System.out.println("No hay libros en la biblioteca.");
        } else {
            for (Libro libro : libros) {
                libro.mostrarInformacion();
            }
        }
    }

    // Métodos para manejar usuarios
    public void agregarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void mostrarUsuarios() {
        if (usuarios.isEmpty()) {
            System.out.println("No hay usuarios registrados en la biblioteca.");
        } else {
            for (Usuario usuario : usuarios) {
                usuario.mostrarInformacion();
            }
        }
    }
}
