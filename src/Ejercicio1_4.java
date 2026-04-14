import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Ejercicio1_4 {
    // Excepcion sin verificar: el compilador no obliga a manejarla
    // Subclases de RunTime Exception
    public static void noVerificada() {
        try {
            int resultado = 10/0; // Error: no se puede dividir entre 0
        } catch (ArithmeticException ex) {
            ex.printStackTrace();
        }
    }

    // Excepcion verificada: el compilador obliga a manejarla
    // Si no la manejas, el programa no compila
    public static void verificada() {
        try {
            Scanner in = new Scanner(new File("test.in"));
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
        }
    }

    // Error. Los errores en Java no se pueden manejar (la JVM falla)
    public static void error () {
        throw new VirtualMachineError ("Error grave en la JVM") {};
    }
}