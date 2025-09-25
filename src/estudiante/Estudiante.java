package estudiante;

public class Estudiante {
    private String nombre;
    private int edad;
    private double promedio;

    public Estudiante() {

    }

    public Estudiante(String nombre, int edad, double promedio) {
        this.nombre = nombre;
        this.edad = edad;
        this.promedio = promedio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()) {
            this.nombre = nombre;
        } else {
            System.out.println("el nombre debe contener algo");
        }
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad > 0) {
            this.edad = edad;
        } else {
            System.out.println("la edad debe ser mayor a 0");
        }
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        if (promedio >= 0 && promedio <= 5) {
            this.promedio = promedio;
        } else {
            System.out.println("el promedi debe ser mayor o igual a cero y menor o igual a 5");

        }

    }

    void cambiarPromedio(double promedioNuevo) {
        if (promedioNuevo >= 0 && promedioNuevo <= 5) {
            promedio = promedioNuevo;
        } else {
            System.out.println("el promedi debe ser mayor o igual a cero y menor o igual a 5");

        }
    }

    void mostrarInformacion() {
        System.out.println("el nombre del estudiante es: " + nombre);
        System.out.println("la edad del estudiante es: " + edad);
        System.out.println("el promedio del estudiante es:" + promedio);
    }

}
