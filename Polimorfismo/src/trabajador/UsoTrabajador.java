package trabajador;

public class UsoTrabajador {

    public static void ejecutar() {

        System.out.println("\n=== TRABAJADOR Y TRABAJADOR_POR_HORA ===");

        Trabajador t = new TrabajadorPorHora(40, 30); 

        System.out.println("Pago total: " + t.calcularPago());
    }
}