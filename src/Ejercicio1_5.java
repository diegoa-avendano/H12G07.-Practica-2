public class Ejercicio1_5 {

    // Metodo que declara y lanza la excepcion
    public static void declarar() throws ArithmeticException { // Se advierte que pueda haber errores de aritmetica
        System.out.println ("Enter declarar()");
        System.out.println ("Exit declarar():");
    }

    // Metodo que lanza la excepcion
    public static void lanzar() throws ArithmeticException { // Se advierte que pueda haber errores de aritmetica
        System.out.println ("Enter lanzar()");
        throw new ArithmeticException ("Error lanzado desde lanzar"); // Crea y lanza la excepcion
    }

    // Metodo que captura la excepcion
    public static void capturar() {
        System.out.println("Enter metodoCaptura()");
        // Try-catch para manejar la excepcion
        try {
            lanzar(); // Llama al metodo que lanza la excepcion
        } catch (ArithmeticException ex) {
            ex.printStackTrace(); // Captura y muestra el error
        }
        System.out.println("Exit metodoCaptura()");
    }

    // Metodo que propaga la excepcion
    public static void propagar() throws ArithmeticException { // Se advierte que puede haber errores de aritmetica
        System.out.println("Enter metodoPropagas()");
        lanzar(); // No usa la estructura try-catch, sino que la propaga hacia arriba
        System.out.println("Exit metodoPropagas()");
    }
}