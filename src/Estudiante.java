public class Estudiante {
    String nombre;
    double nota1;
    double nota2;
    double nota3;

    void calcularnota(double resultado) {
        resultado = nota1 + nota2 + nota3;
        resultado = resultado / 3;
        System.out.println("la nota del estudiante " + nombre + "es: " + resultado);
    }

    public static void main(String[] args) {
        Estudiante estudiante = new Estudiante();
        estudiante.nombre = "andres";
        estudiante.nota1 = 3.5;
        estudiante.nota2 = 3.0;
        estudiante.nota3 = 3.5;

        estudiante.calcularnota(0);

    }
}
