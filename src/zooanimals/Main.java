package zooanimals;

public class Main {
    public static void main(String[] args) {
        Animals animal = new Animals();
        animal.nombre="leon";
        animal.especie="mamifero";
        animal.setEdad(8);
        
        animal.celebrarCumpleaños(2);
        animal.mostrarInformacion();
    }
}
