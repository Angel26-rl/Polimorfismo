package cuenta;

public class Cuenta {

    protected double saldo;

    public Cuenta(double saldo) {
        this.saldo = saldo;
    }

    public void depositar(double monto) {
        saldo += monto;
        System.out.println("Depósito: " + monto);
    }

    public void mostrarSaldo() {
        System.out.println("Saldo actual: " + saldo);
    }
}