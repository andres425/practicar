package bankAccount;

public class BankAccount {
    public String numeroCuenta;
    private double balance;
    protected String dueño;

    public String getDueño() {
        return dueño;
    }

    public void setDueño(String dueño) {
        this.dueño = dueño;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposito(double amount) {
        if (amount > 0) {
            balance+=amount;
            System.out.println("se deposito " + amount + " a la cuenta " + numeroCuenta + " a nombre de " + dueño +"ahora tiene un saldo de " + balance);
        } else {
            System.out.println("el deposito debe ser mayor a cero");
        }

    }

    public void retiro(double amount ){
        if (amount<=balance) {
            balance-=amount;
              System.out.println("se retiro " + amount + " a la cuenta " + numeroCuenta + " a nombre de " + dueño +" y le quedo un saldo de "+ balance);
        }else{
            System.out.println("no tiene saldo suficiente");
        }
    }

}
