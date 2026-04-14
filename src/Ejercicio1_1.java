import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.File;

public class Ejercicio1_1 {

    // Ejemplo 1: error de compilacion, no maneja la excepcion
    /*
    public static void ejemplo1() {
        Scanner in = new Scanner(new File("test.in"));
    }
    */

    // Ejemplo 2: maneja la excepcion con try-catch
    public static void ejemplo2(){
        try {
            Scanner in = new Scanner(new File ("test.in")); // Se intenta abrir el archivo test.in
        } catch (FileNotFoundException ex) { // Si el archivo no existe se lanza u
            ex.printStackTrace(); // Imprime el fallo
        }
    }

    // Ejemplo 3:
    public static void ejemplo3() throws FileNotFoundException { // Se advierte de un error
        Scanner in = new Scanner(new File("test.in")); // Intenta abrir el archivo, sino se muestra el error
    }
}