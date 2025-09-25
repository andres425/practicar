package car;

public class Main {
    public static void main(String[] args) {
        Car carro1= new Car("toyota", "prado", 2025, 70);
        carro1.acelerar(10);
        carro1.frenar(40);
        carro1.mostrarInformacion();
    }
}
