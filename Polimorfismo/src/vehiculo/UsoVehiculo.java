package vehiculo;

public class UsoVehiculo {

    public static void ejecutar() {

        System.out.println("\n=== VEHÍCULO Y MOTOCICLETA ===");

        Vehiculo v = new Motocicleta(); 

        v.encender();
    }
}