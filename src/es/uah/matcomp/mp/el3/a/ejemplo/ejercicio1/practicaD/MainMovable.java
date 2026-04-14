package es.uah.matcomp.mp.el3.a.ejemplo.ejercicio1.practicaD;

import es.uah.matcomp.mp.el3.a.ejemplo.GsonUtilEjemplo;

public class MainMovable {
    public static void main(String[] args) {
        //Comprueba si faltan argumentos
        if (args.length < 2) {
            System.out.println("Faltan argumentos");
            return;
        }
        //Recorre e imprime los argumentos
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < args.length; i++)
            sb.append("Argumento " + i + ": " + args[i] + "\n");
        System.out.println("Argumentos: \n" + sb);

        String operacion = args[0];
        String fichero = args[1];

        if (operacion.equals("init")) {
            //Crea objeto point
            MovablePointD point = new MovablePointD(3, 7, 9, 1);
            //Guardar el objeto en un archivo JSON
            GsonUtilEjemplo.guardarObjetoEnArchivo(fichero, point);
            System.out.println("Fichero cargado: " + fichero);
        } else if (operacion.equals("show")) {
            //Cargar el objeto desde el archivo JSON
            MovablePointD point = GsonUtilEjemplo.cargarObjetoDesdeArchivo(fichero, MovablePointD.class);
            if (point != null) {
                System.out.println("X: " + point.x);
                System.out.println("Y: " + point.y);
                System.out.println("XSpeed: " + point.xSpeed);
                System.out.println("YSpeed: " + point.ySpeed);
            }
        }
    }
}
