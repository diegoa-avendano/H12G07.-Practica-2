package es.uah.matcomp.mp.el3.a.ejemplo.ejercicio1.practicaC;

import es.uah.matcomp.mp.el3.a.ejemplo.GsonUtilEjemplo;

public class MainShapeRectangle {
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
            //crea objeto rectangulo
            RectangleC rectangle = new RectangleC(15,5,"Rojo",true);
            //Guardar el objeto en un archivo JSON
            GsonUtilEjemplo.guardarObjetoEnArchivo(fichero, rectangle);
            System.out.println("Fichero cargado: " + fichero);
        } else if (operacion.equals("show")) {
            //Cargar el objeto desde el archivo JSON
            RectangleC rectangle = GsonUtilEjemplo.cargarObjetoDesdeArchivo(fichero, RectangleC.class);
            if (rectangle != null) {
                System.out.println("Width: " + rectangle.getWidth());
                System.out.println("Length: " + rectangle.getLength());
                System.out.println("Color: " + rectangle.getColor());
                System.out.println("Filled: " + rectangle.isfilled());
                System.out.println("Area: " + rectangle.getArea());
                System.out.println("Perimeter: " + rectangle.getPerimeter());
            }
        }

    }
}
