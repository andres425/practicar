package cine;

public class Main {
 public static void main(String[] args) {
    Pelicula pelicula1 =new Pelicula();
    pelicula1.titulo="happy gilmore";
    pelicula1.duracion="2 horas";
    pelicula1.clasificacion="comedia";
    pelicula1.mostrarInformacion();

    Sala sala1 = new Sala();
    sala1.numeroSala="1";
    sala1.capacidad=20;
    sala1.asientosOcupados=10;
    sala1.reservar(2);
    sala1.mostrarDisponibles();
 }   
}
