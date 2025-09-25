package zooanimals;

public class Animals {
    public String nombre;
    protected String especie;
    private int edad;

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad > 0) {
            this.edad = edad;

        } else {
            System.out.println("la edad debe ser mayor a 0");
        }
    }

    public void celebrarCumpleaños(int cumpleaños){
        if (cumpleaños==1) {
            edad+=cumpleaños;
        }else{
            System.out.println("el animal debe cumplir un solo año");
        }
    }

    public void mostrarInformacion(){
        System.out.println("el animal "+nombre +" de la especie "+especie+" cumplio un año ahora tiene"+ edad);
    }
}
