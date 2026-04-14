package es.uah.matcomp.mp.el3.a.ejemplo.ejercicio1.practicaC;

import es.uah.matcomp.mp.el3.a.ejemplo.GsonUtilEjemplo;

public class MainPersonStudent {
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

        String operacion = args[0];
        String fichero = args[1];

        if (operacion.equals("init")) {
            //crea objeto estudiante
            StudentC student = new StudentC("Josefina","CaLle Palacios ","Informatica",2013,12);
            //Guardar el objeto en un archivo JSON
            GsonUtilEjemplo.guardarObjetoEnArchivo(fichero, student);
            System.out.println("Fichero cargado: " + fichero);
        } else if (operacion.equals("show")) {
            //Cargar el objeto desde el archivo JSON
            StudentC student = GsonUtilEjemplo.cargarObjetoDesdeArchivo(fichero, StudentC.class);
            if (student != null) {
                System.out.println("Name: " + student.getName());
                System.out.println("Address: " + student.getAddress());
                System.out.println("Program: " + student.getProgram());
                System.out.println("Year: " + student.getYear());
                System.out.println("Fee: " + student.getFee());
            }
        }

    }
}
