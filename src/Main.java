import java.io.FileNotFoundException;

public class Main{
    public static void main(String[] args) {

        //EJERCICIO 1.1
        System.out.println("EJERCICIO 1.1");

        // El ejemplo 1 no compila

        // Ejemplo 2
        System.out.println("Ejemplo 2");
        Ejercicio1_1.ejemplo2();

        //Ejemplo 3
        System.out.println("Ejemplo 3");
        // Ponemos aqui la estructura try-catch porque en este ejemplo es el main quien la recibe y gestiona
        try {
            Ejercicio1_1.ejemplo3();
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
        }

        // EJERCICIO 1.2
        System.out.println("EJERCICIO 1.2");
        // Con la estructura try-catch cerramos la excepcion para que se puede ejecutar en otro ejercicio
        try {
            Ejercicio1_2.metodoA();
        } catch (ArithmeticException ex) {
            ex.printStackTrace();
        }

        // EJERCICIO 1.3
        System.out.println("EJERCICIO 1.3");
        Ejercicio1_3.metodoA2();

        // EJERCICIO 1.4
        System.out.println("EJERCICIO 1.4");
        Ejercicio1_4.noVerificada();
        Ejercicio1_4.verificada();
        // Tenemos que envolver el error en try-catch para que podamos imprimir la continuacion de programa
        try {
            Ejercicio1_4.error();
        } catch (Error ex) {
            ex.printStackTrace();
        }
        // EJERCICIO 1.5
        System.out.println("EJERCICIO 1.5");
        Ejercicio1_5.declarar();
        // Estructura try-catch para capturar la excepcion
        try {
            Ejercicio1_5.lanzar();
        } catch (ArithmeticException ex) {
            ex.printStackTrace();
        }
        Ejercicio1_5.capturar();
        // Estructura try-catch para capturar la excepcion
        try {
            Ejercicio1_5.propagar();
        } catch (ArithmeticException ex) {
            ex.printStackTrace();
        }

        // EJERCICIO 1.6
        System.out.println("EJERCICIO 1.6");
        // Ejemplo 1
        System.out.println("Ejemplo 1");
        Ejercicio1_6.ejemplo1();
        // Ejemplo 2
        System.out.println("Ejemplo 2");
        try {
            Ejercicio1_6.ejemplo2();
        } catch (ArithmeticException ex) {
            ex.printStackTrace();
        }

        // EJERCICIO 1.7
        System.out.println("EJERCICIO 1.7");
        try {
            Ejercicio1_7.Array();
            Ejercicio1_7.Null();
            Ejercicio1_7.NumberFormat();
            Ejercicio1_7.ClassCast();
            Ejercicio1_7.ilegalArgument();
            Ejercicio1_7.ilegalState();
            Ejercicio1_7.noClassDefFound();
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        //EJERCICIO 1.8
        System.out.println("EJERCICIO 1.8");
            try {
                Ejercicio1_8.probador(1);
                Ejercicio1_8.probador(0);
            } catch (MiExcepcion ex) {
                ex.printStackTrace();
            }
    }
}