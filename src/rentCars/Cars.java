package rentCars;

public class Cars {
    public String marca;
    private double precioDia;
    protected String modelo;

    public Cars (String marca, double precioDia, String modelo){
        this.marca=marca;
        this.precioDia=precioDia;
        this.modelo=modelo;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public double getPrecioDia(){
        return precioDia;
    }

    public void setPrecioDia(double precioDia){
        if (precioDia>0) {
            this.precioDia=precioDia;
        }else{
            System.out.println("el precio del dia debe ser mayor a 0");
        }
    }

    public void alquiler(int dia){
        precioDia*=dia;
        System.out.println("el carro de la marca "+marca+" y modelo "+ modelo+" que estuvo "+dia +" dias alquilado tiene que pagar "+precioDia);
    }
}
