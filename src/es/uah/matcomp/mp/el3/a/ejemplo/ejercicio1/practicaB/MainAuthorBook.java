package es.uah.matcomp.mp.el3.a.ejemplo.ejercicio1.practicaB;

import es.uah.matcomp.mp.el3.a.ejemplo.GsonUtilEjemplo;


public class MainAuthorBook {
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
            //Crea objeto author
            AuthorB author = new AuthorB("Emily","Emily@gmail.com");
            //crea objeto book con author
            BookB book = new BookB("12345", "Cuatro Caminos",author,19,0);
            //Guardar el objeto en un archivo JSON
            GsonUtilEjemplo.guardarObjetoEnArchivo(fichero, book);
            System.out.println("Fichero cargado: " + fichero);
        } else if (operacion.equals("show")) {
            //Cargar el objeto desde el archivo JSON
            BookB book = GsonUtilEjemplo.cargarObjetoDesdeArchivo(fichero, BookB.class);
            if (book != null) {
                System.out.println("Isbn: " + book.getIsbn());
                System.out.println("Name: " + book.getName());
                System.out.println("Author´s name: " + book.getAuthor().getName());
                System.out.println("Email: " + book.getAuthor().getEmail());
                System.out.println("Price: " + book.getPrice());
                System.out.println("Qty: " + book.getQty());
            }
        }

    }
}
