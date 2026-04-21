package producto;

public class ProductoDigital extends Producto {

    private String formato;

    public ProductoDigital(String nombre, double precio, String formato) {
        super(nombre, precio);
        this.formato = formato;
    }

    @Override
    public String mostrarDescripcion() {
        return "Producto Digital: " + nombre +
               " | Precio: " + precio +
               " | Formato: " + formato;
    }
}