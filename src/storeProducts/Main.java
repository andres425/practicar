package storeProducts;

public class Main {
    public static void main(String[] args) {
        Products producto = new Products();
        producto.nombre="teclado";
        producto.categoria="tecnologia";
        producto.setExistencias(5);

        producto.agregarStock(2);
        producto.vender(5);
        producto.mostrarInformacion();
    }
}
