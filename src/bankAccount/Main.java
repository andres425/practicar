package bankAccount;

public class Main {
    public static void main(String[] args) {
        BankAccount persona1 = new BankAccount();
        persona1.dueño="andres";
        persona1.numeroCuenta="123";
        persona1.setBalance(1000);

        persona1.deposito(100);
        persona1.retiro(50);
        persona1.retiro(10000);

        

    }
}
