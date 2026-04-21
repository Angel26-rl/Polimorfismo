package empleado;

public class UsoEmpleado {

    public static void ejecutar() {

        System.out.println("\n=== EMPLEADO Y VENDEDOR ===");

        Empleado emp = new Vendedor("Angel", 500); 

        System.out.println(emp.resumen());
    }
}