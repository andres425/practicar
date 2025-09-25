package biblioteca;

public class Libro {
    private String titulo;
    private String autor;
    private boolean disponible;

    public Libro(){
        this.titulo="";
        this.autor="";
        this.disponible=true;
    }

    public Libro(String titulo,String autor ){
        setTitulo(titulo);
        setAutor(autor);
        this.disponible=true;
        
    }

    public String getTitulo(){
        return titulo;
    }

    public void setTitulo(String titulo){
        if (titulo != null && !titulo.trim().isEmpty()) {
            this.titulo=titulo;
        }else{
            System.out.println("el titulo del libro debe contener algo");
        }
    }

    public String getAutor(){
        return autor;
    }

    public void setAutor(String autor){
        if (autor!= null && !autor.trim().isEmpty()) {
            this.autor=autor;
        }else{
            System.out.println("el autor debe contener algo");
        }
    }

    public boolean isDisponible(){
        return disponible;
    }

    public void prestar(){
        if (disponible) {
            disponible=false;
            System.out.println("el libro "+titulo+" a sido prestado");
        }else{
            System.out.println("el libro no esta disponible");
        }
    }

    public void devolver(){
        if (!disponible) {
            disponible=true;
            System.out.println("el libro "+titulo + "se ha devuelto" );
        }else{
            System.out.println("el libro no estaba prestado");
        }
    }

    public void mostrarInformacion(){
        System.out.println("el nombre del libro es: "+titulo);
        System.out.println("el autor del libro es: "+autor);
       if (disponible) {
        System.out.println("el libro esta disponible");
       }else{
        System.out.println("el libro no esta disponible");
       }
    }
}
