package storeProducts;

public class Products {
    public String nombre;
    private int existencias;
    protected String categoria;

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getExistencias() {
        return existencias;
    }

    public void setExistencias(int existencias) {
        if (existencias > 0) {
            this.existencias = existencias;
        } else {
            System.out.println("el numero de existencias debe ser mayor a 0");
        }
    }

    public void agregarStock (int cantidad){
        if (cantidad>0) {
            existencias+=cantidad;
            System.out.println("se agregaron "+cantidad+" unidades de "+ nombre );
        }else{
            System.out.println("la cantidad debe ser mayor a 0");
        }
    }

    public void vender (int cantidad){
        if (cantidad<=existencias) {
            existencias-=cantidad;
            System.out.println("se vendieron "+cantidad+" unidades de "+nombre);
        }else{
            System.out.println("no hay suficiente en stock");
        }
    }

    public void mostrarInformacion(){
        System.out.println("del producto "+nombre+" de la categoria "+categoria+" hay un stock de "+existencias);
        
    }
}
