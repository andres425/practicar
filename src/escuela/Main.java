package escuela;

public class Main {
    public static void main(String[] args) {
        // Crear un profesor
        Profesor profe = new Profesor("Carlos Pérez", "Matemáticas");

        // Crear estudiantes
        Estudiante est1 = new Estudiante("Ana López", 1, 4.5);
        Estudiante est2 = new Estudiante("Juan Gómez", 2, 3.8);
        Estudiante est3 = new Estudiante("María Díaz", 3, 4.2);

        // Crear curso con profesor
        Curso curso = new Curso("Álgebra", profe);

        // Agregar estudiantes al curso
        curso.agregarEstudiante(est1);
        curso.agregarEstudiante(est2);
        curso.agregarEstudiante(est3);

        // Mostrar la información completa del curso
        curso.mostrarInformacion();

        // Probar actualización de promedio
        est2.actualizarPromedio(4.0);
        System.out.println("\nDespués de actualizar promedio de Juan:\n");
        curso.mostrarEstudiantes();
    }
}
