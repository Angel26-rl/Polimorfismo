package instrumento;

public class UsoInstrumento {

    public static void ejecutar() {

        System.out.println("\n=== INSTRUMENTO Y GUITARRA ===");

        Instrumento i = new Guitarra(); 

        i.tocar();
    }
}