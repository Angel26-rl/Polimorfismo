package cuenta;

public class CuentaAhorro extends Cuenta {

    private double interes; // porcentaje

    public CuentaAhorro(double saldo, double interes) {
        super(saldo);
        this.interes = interes;
    }

    @Override
    public void depositar(double monto) {
        double interesGanado = monto * interes;
        saldo += monto + interesGanado;

        System.out.println("Depósito: " + monto);
        System.out.println("Interés aplicado: " + interesGanado);
    }
}