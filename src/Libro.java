public class Libro {
    String titulo;
    String autor;
    int numPaginas;
    
    void mostrarinformacion(){
        System.out.println("el titulo del libro es: "+titulo+"el nombre del autor es: "+autor+ " el numero de paginas es: "+numPaginas);
    }


    public static void main(String[] args) {
        Libro informacion = new Libro();
        informacion.titulo="el caballero ";
        informacion.autor="juanito ";
        informacion.numPaginas=200 ;

        informacion.mostrarinformacion();
    }
    
}
