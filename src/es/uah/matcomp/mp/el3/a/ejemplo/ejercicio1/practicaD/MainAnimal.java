package es.uah.matcomp.mp.el3.a.ejemplo.ejercicio1.practicaD;

import es.uah.matcomp.mp.el3.a.ejemplo.GsonUtilEjemplo;

public class MainAnimal {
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
            //Crea objeto nuevo de gato, perro y bigdog
            CatD cat = new CatD("Neeve");
            DogD dog = new DogD("lizzy");
            BigDogD bigdog = new BigDogD("Goofy");
            //Guardar los objetos en su fichero JSON
            GsonUtilEjemplo.guardarObjetoEnArchivo("cat.json", cat);
            System.out.println("Fichero cargado");
            GsonUtilEjemplo.guardarObjetoEnArchivo("dog.json", dog);
            System.out.println("Fichero cargado");
            GsonUtilEjemplo.guardarObjetoEnArchivo("bigdog.json", bigdog);
            System.out.println("Fichero cargado");
        } else if (operacion.equals("show")) {
            //Cargar los objetos desde su fichero JSON
            CatD cat = GsonUtilEjemplo.cargarObjetoDesdeArchivo("cat.json", CatD.class);
            DogD dog = GsonUtilEjemplo.cargarObjetoDesdeArchivo("dog.json", DogD.class);
            BigDogD bigdog = GsonUtilEjemplo.cargarObjetoDesdeArchivo("bigdog.json", BigDogD.class);
            if (cat != null) System.out.println("Cat: " + cat.getName()); cat.greets();
            if (dog != null) System.out.println("Dog: " + dog.getName()); dog.greets();
            if (bigdog != null) System.out.println("BigDog: " + bigdog.getName()); bigdog.greets();
        }
    }
}

