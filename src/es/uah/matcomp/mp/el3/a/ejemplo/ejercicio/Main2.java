package es.uah.matcomp.mp.el3.a.ejemplo.ejercicio;

import es.uah.matcomp.mp.el3.a.ejemplo.GsonUtilEjemplo;

public class Main2 {
    public static void main(String[] args) {
        //Comprueba si faltan argumentos
        if(args.length < 2) {
            System.out.println("Faltan argumentos");
            return;
        }

        //Recorre e imprime los argumentos
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < args.length; i++)
            sb.append("Argumento " + i +": " +args[i] + "\n");
        System.out.println("Argumentos: \n" + sb);
        //de aqui se obtiene al ejecutar argumento 0: init, argumento 1:alumno.json y fichero cargado: alumno.json
        String operacion = args[0];
        String fichero = args[1];

        if (operacion.equals("init")) {
            //crea un objeto alumno
            //Dato1
            //Alumno alumno = new Alumno("Leila", 12,5,"Matematicas","bueno");
            //Dato2
            Alumno alumno = new Alumno("Paco", 16,7,"Lengua","regular");
            //Guardar el objeto alumno en un archivo JSON
            GsonUtilEjemplo.guardarObjetoEnArchivo(fichero, alumno);
            System.out.println("Fichero cargado: " + fichero);
        } else if (operacion.equals("show")) {
            //Cargar el objeto desde el archivo JSON
            Alumno alumno = GsonUtilEjemplo.cargarObjetoDesdeArchivo(fichero, Alumno.class);
            if (alumno != null) {
                System.out.println("Nombre: " + alumno.nombre);
                System.out.println("Edad: " + alumno.edad);
                System.out.println("Nota: " + alumno.nota);
                System.out.println("Asignatura: " + alumno.asignatura);
                System.out.println("Comportamiento: " + alumno.comportamiento);
            }
        }

    }
}


//java -jar MATCOMP-GSON.jar Hola Mundo Cruel: La salida son 3 argumentos separados(Hola, Mundo, Cruel)
//java -jar MATCOMP-GSON.jar "Hola Mundo Cruel": La salida es un solo argumento (Hola Mundo Cruel)
//Existe esa diferencia porque las comillas cuentan la frase como un unico argumento y sin ellas las dividen en argumentos distintos