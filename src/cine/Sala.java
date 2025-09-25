package cine;

public class Sala {
    String numeroSala;
    int capacidad;
    byte asientosOcupados;

    void reservar(int cantidad) {
        if (capacidad > asientosOcupados) {
           capacidad-=asientosOcupados;
           capacidad-=cantidad;
         
            System.out.println("se hizo una reserva de "+cantidad+" asientos");
        } else {
            System.out.println("no hay asientos disponibles");
        }
    }

    void mostrarDisponibles() {
        System.out.println("el numero de asientos disponibles en la sala "+numeroSala+" es " +capacidad );
    }

    
}
