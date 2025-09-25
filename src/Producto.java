public class Producto {
    String codigo;
    String nombre;
    float precio;
    int stock;

    void vender(int cantidad) {
        stock-=cantidad;

        System.out.println(" se vendieron " + cantidad + " de " + nombre + " con codigo " + codigo + " ahora quedaron "
                + stock + " en stock");
    }
public static void main(String[] args) {
    Producto producto1 = new Producto();
    producto1.codigo="1";
    producto1.nombre="arroz";
    producto1.precio=3000;
    producto1.stock=20;

    producto1.vender(10);
}
}
