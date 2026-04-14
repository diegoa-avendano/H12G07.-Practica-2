package es.uah.matcomp.mp.el3.a.ejemplo.ejercicio4y5;
import es.uah.matcomp.mp.el3.a.ejemplo.GsonUtilEjemplo;
import java.util.Arrays;

public class Main4 {
    public static void main(String[] args) {
        //Comprueban si faltan argumentos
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
            //Estructura del codigo
            //Crea arrary de estudiantes
            Estudiante[] estudiantes = {
                    new Estudiante("Luisa", "Gomez", 13),
                    new Estudiante("Alex", "Perez", 15),
                    new Estudiante("Georgina", "Fernandez", 9),
            };
            //Crea asigantura con el array
            Asignatura asignatura = new Asignatura("Lengua", estudiantes);
            //Guardar el objeto en un archivo JSON
            GsonUtilEjemplo.guardarObjetoEnArchivo(fichero, asignatura);
            System.out.println("Fichero cargado: " + fichero);
        } else if (operacion.equals("show")) {
            //Cargar el objeto desde el archivo JSON
            Asignatura asignatura = GsonUtilEjemplo.cargarObjetoDesdeArchivo(fichero, Asignatura.class);
            if (asignatura != null) {
                System.out.println("Asignatura: " + asignatura.asignatura);
                System.out.println("Asignaturas: " + Arrays.toString(asignatura.estudiantes));
            }
        }
    }
}

//EJERCICIO 4
//Si se pueden modificar los datos, y con el show, Gson leera el fichero modificado con los nuevos objetos cargados.

//EJERCICIO 5
//Podemos encontrar varias diferencias entre la serializacion en Java y Gson. Alguna de ellas son:
// la serializacion en Java no es legible por humanos puesto que codifica objetos en binario(bytes) mientras que Gson convierte objetos en JSON, que es legible para los humanos.
//Gson: cualquier lenguaje puede leerlo. Serializacion: solo Java lo puede leer.
//Gson es mas flexible y mas seguro que la serializacion(deserializacion)
//En la serializacion en Java es necesario implementar las interfaces, mientras que Gson no.