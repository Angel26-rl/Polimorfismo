package transporte;

public class UsoTransporte {

    public static void ejecutar() {

        System.out.println("\n=== TRANSPORTE Y AVION ===");

        Transporte t = new Avion(); 

        t.moverse();
    }
}