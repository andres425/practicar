public class Coche {
    String marca;
    String modelo;
    int velocidad;

    void acelerar (int incremento){
        velocidad+=incremento;
        System.out.println("el coche acelero un : "+incremento+" su velocidad actual es: "+velocidad); 
    }    

    void frenar(int decremento){
         velocidad -= decremento;
        if (velocidad < 0) {
            velocidad = 0; 
        }
        System.out.println("El coche ha frenado " + decremento + " km/h. Velocidad actual: " + velocidad + " km/h");
    }

    void mostrardatos(){
        System.out.println("el coche de la marca "+marca+" y modelo "+modelo+" tiene una velocidad de "+velocidad);
    }

    public static void main(String[] args) {
        Coche coche1 =new Coche();
        coche1.marca="toyota";
        coche1.modelo="corola";
        coche1.velocidad=40;

        coche1.mostrardatos();
        coche1.acelerar(20);
        coche1.frenar(10);
    }
    }

