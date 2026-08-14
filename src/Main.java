public class Main {
    public static void main(String[] args) {

        Persona persona1 = new Persona(
                "Daniel", 18, "daniel@email.com");

        Persona persona2 = new Persona(
                "Ana", 20, "ana@email.com");

        System.out.println("PERSONAS REGISTRADAS");
        System.out.println("--------------------");
        System.out.println(persona1);
        System.out.println(persona2);

        // Esta línea permite colocar un breakpoint con F9
        // para practicar la depuración.
        persona1.setEdad(19);

        System.out.println();
        System.out.println("Después del cambio:");
        System.out.println(persona1);
    }
}
