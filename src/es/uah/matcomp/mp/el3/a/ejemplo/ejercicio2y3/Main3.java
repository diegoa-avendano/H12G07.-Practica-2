package es.uah.matcomp.mp.el3.a.ejemplo.ejercicio2y3;
import es.uah.matcomp.mp.el3.a.ejemplo.GsonUtilEjemplo;
import java.util.Arrays;

public class Main3 {
    public static void main(String[] args) {
        //Comprueban si faltan los argumentos
        if(args.length < 2) {
            System.out.println("Faltan argumentos");
            return;
        }

        //Recorre e imprime los argumentos
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < args.length; i++)
            sb.append("Argumento " + i +": " +args[i] + "\n");
        System.out.println("Argumentos: \n" + sb);

        String operacion = args[0];
        String fichero = args[1];

        if (operacion.equals("init")) {
            //creamos nota
            Nota n = new Nota(9,"Historia");
            //ejercicio 3
            //crear array de asignaturas
            String[] asignaturas = {"Matematicas", "Lengua", "Historia"};
            //crear alumno con array con
            alumno2 alumno = new alumno2("Paco", 16,n,asignaturas);
            //Guardar el objeto alumno en un archivo JSON
            GsonUtilEjemplo.guardarObjetoEnArchivo(fichero, alumno);
            System.out.println("Fichero cargado: " + fichero);
        } else if (operacion.equals("show")) {
            //Cargar el objeto desde el archivo JSON
            alumno2 alumno = GsonUtilEjemplo.cargarObjetoDesdeArchivo(fichero, alumno2.class);
            if (alumno != null) {
                System.out.println("Nombre: " + alumno.nombre);
                System.out.println("Edad: " + alumno.edad);
                System.out.println("Nota: " + alumno.nota2.nota);
                System.out.println("Asignatura: " + alumno.nota2.asignatura);
                //ejercicio 3
                System.out.println("Asignaturas: " + Arrays.toString(alumno.asignatura));
            }
        }

    }
}
//Lo que ocuure es que sigue funcionando el codigo puesto que se permite ejecutar objetos dento de objetos
//cuando quiero guardar un array Gson lo convierte en una lista de Json y cuando el array esta dentro de un objeto se convierte en lista dentro de ese objeto