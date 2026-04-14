import java.io.File;
import java.util.Scanner;

public class Ejercicio1_3 {
    // Metodo A2 que llama al metodo B2 con try-catch
    public static void metodoA2() {
        System.out.println("Enter metodoA2()");
        // Estructura try-catch que captura la excepcion
        try {
            metodoB2();
        } catch (ArithmeticException ex){
            ex.printStackTrace();
        }
        System.out.println("Exit metodoA2()");
    }

    // Metodo B2 que llama el matodo C2
    public static void metodoB2() throws ArithmeticException {
        System.out.println("Enter metodoB2()");
        metodoC2();
        System.out.println("Exit metodoB2()");
    }

    // Metodo C2 que llama al metodo D2
    public static void metodoC2() throws ArithmeticException {
        System.out.println("Enter metodoC2()");
        metodoD2();
        System.out.println("Exit metodoC2()");
    }

    // Metodo D2 que crea y lanza la excepcion
    public static void metodoD2() throws ArithmeticException {
        System.out.println("Enter metodoD2()");
        throw new ArithmeticException("Error en metodoD2"); // Lanzamos la excepcion nosotros mismos
    }
}