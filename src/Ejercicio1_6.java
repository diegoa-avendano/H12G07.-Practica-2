import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class Ejercicio1_6 {
    public static void ejemplo1() {
        try { // Se intenta ejecutar lo que va dentro de try, si hay error se pasa a catch
            System.out.println("Inicio ejemplo 1");
            Scanner in = new Scanner(new File ("test in")); // Intenta abrrir el archivo
            System.out.println("Archivo encontrado");
        } catch (FileNotFoundException ex) { // Captura error
            System.out.println("Error: archivo no encontrado");
        } finally { // Siempre se ejecuta
            System.out.println("Fin");
        }
        System.out.println("Continua el programa..."); // Continuacion del programa despues de la estructura try-catch-finally
    }

    public static void ejemplo2() {
        System.out.println("Inicio ejemplo 2");
        try { // Se intenta ejecutar, sino se pasa al catch
            System.out.println(1/0);
        // No hay catch, por tanto, se ejecuta lo siguiente
        } finally {  // Se ejecuta siempre
            System.out.println("Fin");
        }
    }
}