package persona;

public class Estudiante extends Persona {

    private String carnet;
    private String carrera;

    public Estudiante(String nombre, String carnet, String carrera) {
        super(nombre);
        this.carnet = carnet;
        this.carrera = carrera;
    }

    @Override
    public String presentarse() {
        return "Soy " + nombre + 
               " | Carnet: " + carnet + 
               " | Carrera: " + carrera;
    }
}