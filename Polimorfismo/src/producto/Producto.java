package producto;

public class Producto {

    protected String nombre;
    protected double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String mostrarDescripcion() {
        return "Producto: " + nombre + " | Precio: " + precio;
    }
}