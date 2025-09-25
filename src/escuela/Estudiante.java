package escuela;

public class Estudiante {
    private String nombre;
    private int id;
    private double promedio;

    public Estudiante(){
        this.nombre="";
        this.id=0;
        this.promedio=0;
    }

    public Estudiante(String nombre, int id, double promedio){
        setNombre(nombre);
        setId(id);
        setPromedio(promedio);
    }

    public String getNomobre(){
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

    public double getPromedio(){
        return promedio;
    }

    public void setPromedio(double promedio){
        if (promedio>=0 && promedio<=5) {
            this.promedio=promedio;
        }else{
            System.out.println("el promedio debe ser mayor o igual a 0 y menor o igual a 5");
        }
    }

    public void actualizarPromedio(double nuevoNota){
        if (nuevoNota>=0 && nuevoNota<=5) {
            promedio=nuevoNota;
            System.out.println("la nota se actualizo ahora es: "+nuevoNota);
        }else{
            System.out.println("la nueva nota debe ser mayor o igual a 0 y menor o igual a 5");
        }
    }

    public void mostrarInformacion(){
        System.out.println("el nombre del estudiante es: "+nombre);
        System.out.println("el id del estudiante es: "+id);
        System.out.println("el promedio del estudiate es: "+promedio);
    }
}
