package es.uah.matcomp.mp.el3.a.ejemplo.ejercicio1.practicaA;

import es.uah.matcomp.mp.el3.a.ejemplo.GsonUtilEjemplo;

public class MainRectangle {
    public static void main(String[] args) {
        //Comprueba si faltan argumentos
        if(args.length < 2) {
            System.out.println("Faltan argumentos");
            return;
        }

        //Recorre y argumentos
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < args.length; i++)
            sb.append("Argumento " + i +": " +args[i] + "\n");
        System.out.println("Argumentos: \n" + sb);

        String operacion = args[0];
        String fichero = args[1];

        if (operacion.equals("init")) {
            //Crea un objeto rectangle nuevo
            RectangleA rectangle = new RectangleA(3,5);
            //Guardar el objeto en un archivo JSON
            GsonUtilEjemplo.guardarObjetoEnArchivo(fichero, rectangle);
            System.out.println("Fichero cargado: " + fichero);
        } else if (operacion.equals("show")) {
            //Cargar el objeto desde el archivo JSON
            RectangleA rectangle = GsonUtilEjemplo.cargarObjetoDesdeArchivo(fichero, RectangleA.class);
            if (rectangle != null) {
                System.out.println("Length: " + rectangle.getLength());
                System.out.println("Width: " + rectangle.getWidth());
                System.out.println("Area: " + rectangle.getArea());
                System.out.println("Perimetro: " + rectangle.getPerimeter());
            }
        }

    }
}
