package estudiante;

public class Main {
    public static void cambiarNombre(Estudiante newEstudiante){
        newEstudiante.setNombre("andres");
    }

    public static void main(String[] args) {
        Estudiante estudiante= new Estudiante("mauricio", 20, 3);
        estudiante.mostrarInformacion();
        estudiante.cambiarPromedio(5.0);
        estudiante.mostrarInformacion();

        cambiarNombre(estudiante);
        estudiante.mostrarInformacion();
    }
}
