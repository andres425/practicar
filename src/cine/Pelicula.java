package cine;

public class Pelicula {
    String titulo;
    String duracion;
    String clasificacion;

    void mostrarInformacion(){
        System.out.println("---------------------");
        System.out.println("la pelicula que se va a proyectar va hacer "+titulo+" tiene una duracion de "+duracion+" y su clacificacion es "+clasificacion);
    }
}
