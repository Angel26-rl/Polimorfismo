package persona;

public class UsoPersona {

    public static void ejecutar() {

        System.out.println("\n=== PERSONA Y ESTUDIANTE ===");

        Persona p = new Estudiante("Angel", "090547", "Ingeniería en Sistemas"); 

        System.out.println(p.presentarse());
    }
}