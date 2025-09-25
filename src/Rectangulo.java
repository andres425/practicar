public class Rectangulo {
    double base;
    double altura;

    void calculararea(double area){
        area = base*altura;
        System.out.println("el area del rectangulo es: "+area);
    }

    void calcularperimetro(double perimetro){
        perimetro= 2*(base+altura);
        System.out.println("el perimetro del rectangulo es:"+perimetro);
    }
    public static void main(String[] args) {
        Rectangulo resultados = new Rectangulo();
        resultados.base=3;
        resultados.altura=5;

        resultados.calculararea(0);
        resultados.calcularperimetro(0);
    }
}
