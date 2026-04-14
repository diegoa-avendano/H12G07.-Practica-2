import java.util.Scanner;

public class Ejercicio1_7 {
    // Ejemplo array: buscar una posicion que no existe
    public static void Array() {
        try {
            int[] array = new int[2]; // array de 3 posiciones
            System.out.println(array[4]); // la posicion 5 no existe, lanza la excepcion
        } catch (ArrayIndexOutOfBoundsException ex) {
            ex.printStackTrace();
        }
    }

    // Ejemplo null
    public static void Null() {
        try {
            String[] texto = new String[4]; // texto vacio
            System.out.println(texto[0].length()); // la longitud es nula
        } catch (NullPointerException ex) {
            ex.printStackTrace();
        }
    }

    // Ejemplo NumberFormat: convertir un esto a numero con formato incorrecto
    public static void NumberFormat(){
        try{
            Integer.parseInt("hola"); // como "hola" es un texto y no un numero, pasa a catch
        } catch (NumberFormatException ex) { // lanza la excepcion
            ex.printStackTrace();
        }
    }

    // Ejemplo ClassCast: convertir un objeto a otro tipo que no le corresponde
    public static void ClassCast() {
        try {
            Object objeto = new Object();
            Integer i = (Integer) objeto; // Object no se puede converitr a Integer
        } catch (ClassCastException ex) {
            ex.printStackTrace();
        }
    }

    // Ejemplo IlegalArgument: argumento no valido
    public static void ilegalArgument() {
        try {
            int[] array = new int[-1]; // no se puede crear array con tamaño negativo
        } catch (IllegalArgumentException ex) {
            ex.printStackTrace();
        }
    }

    //Ejemplo IllegalState: metodo llamado en un momento incorrecto
    public static void ilegalState() {
        try {
            Scanner scanner = new  Scanner(System.in); // creamos el scanner
            scanner.close(); // cerramos el scanner
            scanner.nextLine(); // intentamos usar el scanner despues (no se puede, asi que pasa al catch)
        } catch (IllegalStateException ex) { // lanza la excepcion
            ex.printStackTrace();
        }
    }

    // Ejemplo NoClassDefFound: no se encuentra la clase
    public static void noClassDefFound() {
        try {
            Class.forName("Clase Inexistente"); // se intenta cargar una clase que no existe
        } catch (ClassNotFoundException ex) { // lanza la excepcion
            ex.printStackTrace();
        }
    }
}