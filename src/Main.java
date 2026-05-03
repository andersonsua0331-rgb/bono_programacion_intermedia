public class Main {

    public static void cambiarValores(int x, Persona persona) {
        // Intentar cambiar el valor del primitivo
        x = 99;

        // Cambiar el nombre usando encapsulamiento
        persona.setNombre("Luis");

        // Reasignar el objeto (no afecta al original)
        persona = new Persona("Ana");
    }

    public static void main(String[] args) {
        int a = 10;
        Persona p = new Persona("Carlos");

        System.out.println("ANTES:");
        System.out.println("a = " + a);
        System.out.println("p.nombre = " + p.getNombre());

        cambiarValores(a, p);

        System.out.println("\nDESPUÉS:");
        System.out.println("a = " + a);
        System.out.println("p.nombre = " + p.getNombre());
    }
}