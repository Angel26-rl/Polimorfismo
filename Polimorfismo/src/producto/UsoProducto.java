package producto;

public class UsoProducto {

    public static void ejecutar() {

        System.out.println("\n=== PRODUCTO Y PRODUCTO DIGITAL ===");

        Producto p = new ProductoDigital("Curso Java", 150, "Online"); 

        System.out.println(p.mostrarDescripcion());
    }
}