// Vamos a probar la nueva excepcion que hemos creado en el fichero MiExcepcion
public class Ejercicio1_8 {
    // Metodo que lanza nuestra propia excepcion
    public static void probador (int number) throws MiExcepcion { // advertimos que puede haber una excepcion
        if (number == 0) {
            throw (new MiExcepcion("Numero erroneo"));
        }
        System.out.println("Fin");
    }
}