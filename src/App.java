public class App {

public static class Persona {
String nombre;
String dni;
int edad;

void mostrardatos(){
System.out.println("el nombre de la persona es: "+nombre);
System.out.println("el dni de la persona es: "+ dni);
System.out.println("la persona tiene "+edad+" años ");
}
    
}
    public static void main(String[] args) throws Exception {
      Persona persona1=new Persona();
      persona1.nombre="andres";
      persona1.dni="988348";
      persona1.edad=19;

    Persona persona2 = new Persona();
    persona2.nombre="mauricio";
    persona2.dni="34234";
    persona2.edad=23;

    persona1.mostrardatos();
    persona2.mostrardatos();


    }
}
