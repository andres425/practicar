package escuela;

public class Profesor {
    private String nombre;
    private String materia;

    public Profesor(){
        this.nombre="";
        this.materia="";
    }

    public Profesor(String nombre, String materia){
        setNombre(nombre);
        setMateria(materia);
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

    public String getMateria(){
        return materia;
    }

    public void setMateria(String materia){
        if (materia != null && !materia.trim().isEmpty()) {
            this.materia=materia;
        }else{
            System.out.println("la materia debe contener algo");
        }
    }

    public void mostrarInformacion(){
        System.out.println("el nombre del profesor es:  "+nombre );
        System.out.println("la materia es: "+materia);
    }
}
