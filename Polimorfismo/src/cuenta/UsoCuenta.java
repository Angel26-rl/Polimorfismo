package cuenta;

public class UsoCuenta {

    public static void ejecutar() {

        System.out.println("\n=== CUENTA Y CUENTA_AHORRO ===");

        Cuenta cuenta = new CuentaAhorro(1000, 0.10); 

        cuenta.mostrarSaldo();

        cuenta.depositar(500);

        cuenta.mostrarSaldo();
    }
}