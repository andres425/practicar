package car;

public class Car {
    private String marca;
    private String modelo;
    private int año;
    private double velocidad;

    public Car() {

    }

    public Car(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public Car(String marca, String modelo, int año, double velocidad) {
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.velocidad = velocidad;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca != null && !marca.trim().isEmpty()) {
            this.marca = marca;
        } else {
            System.out.println("la marca debe contener algo");
        }
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (modelo != null && !modelo.trim().isEmpty()) {
            this.modelo = modelo;
        } else {
            System.out.println("el modelo debe contener algo");
        }
    }

    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        if (año > 0 && año <= 2026) {
            this.año = año;
        } else {
            System.out.println("el año debe ser mayor a 0 y menor o igual a 2026");
        }
    }

    public double getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(double velocidad) {
        if (velocidad > 0) {
            this.velocidad = velocidad;
        } else {
            System.out.println("la velocidad debe ser mayor a 0");
        }
    }

    void acelerar(double incremento) {
        if (incremento > 0) {
            velocidad += incremento;
            System.out.println("la velocidad aumento " + incremento);
        } else {
            System.out.println("el incremento debe ser mayor a 0");
        }
    }

    void frenar(double decremento) {
        if (decremento > 0 && decremento <= velocidad) {
            velocidad -= decremento;
            System.out.println("la velocidad desminuyo " + decremento);
        } else {
            System.out.println("el decremento debe ser mayor a 0 y no superar la velocidad actual");
        }

    }

    void mostrarInformacion() {
        System.out.println("la marca del coche es: " + marca);
        System.out.println("el modelo del coche es: " + modelo);
        System.out.println("el año del coche es: " + año);
        System.out.println("la velocidad del coche es: " + velocidad);
    }
}
