public class Circulo {
    double radio;

    void calculararea(double area) {
        area = Math.PI * Math.pow(radio, 2);

        System.out.println("el area del circulo es:" + area);

    }

    void calcularperimetro(double perimetro) {
        perimetro = 2 * Math.PI * radio;
        System.out.println("el perimetro del circulo  es: " + perimetro);
    }

    public static void main(String[] args) {
        Circulo radio = new Circulo();
        radio.radio = 2;

        radio.calculararea(0);
        radio.calcularperimetro(0);
    }

}
