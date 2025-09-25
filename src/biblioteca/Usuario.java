package biblioteca;

public class Usuario {
    private String nombre;
    private int id;

    public Usuario(){
        this.nombre="";
        this.id=0;
    }

    public Usuario(String nombre,int id){
        setNombre(nombre);
        setId(id);
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        if (nombre != null && !nombre.trim().isEmpty()) {
            this.nombre=nombre;
        }else{
            System.out.println("el nombre debe contener algo");
        }
    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        if (id>0) {
            this.id=id;
        }else{
            System.out.println("el id debe ser mayor a 0");
        }
    }

    public void mostrarInformacion(){
        System.out.println("el nombre del usuario es: "+id);
        System.out.println("el id del usuario es: "+id);
    }
}
