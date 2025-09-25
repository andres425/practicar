package practicar;

public class Empleado {
    String nombre;
    int salarioBase;
    int horasExtras;

    int calcularSalario(){
     int pagoHoraExtra = 10000; 
        return salarioBase + (horasExtras * pagoHoraExtra);
    }

    void mostrarInformacion(){
        System.out.println(nombre+ "tiene un salario base de "+salarioBase+" y hizo "+horasExtras+" horas extras su salario sera "+calcularSalario());
    }
}
