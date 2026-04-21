package figura;

public class UsoFigura {

    public static void ejecutar() {

        System.out.println("\n=== FIGURA Y RECTANGULO ===");

        Figura figura = new Rectangulo(5, 10); 

        System.out.println("Área: " + figura.area());
    }
}