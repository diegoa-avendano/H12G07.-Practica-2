package es.uah.matcomp.mp.el3.a.ejemplo;

import com.google.gson.Gson;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;

public class GsonUtilEjemplo {
    //Metodo para guardar un objeto en un archivo JSON
    public static <T> void guardarObjetoEnArchivo(String rutaArchivo, T objeto) {
        Gson gson = new Gson();
        try (FileWriter writer = new FileWriter(rutaArchivo)) {
            gson.toJson(objeto, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    //Metodo para cargar un objeto desde un archivo JSON
    public static <T> T cargarObjetoDesdeArchivo(String rutaArchivo, Class<T> clase) {
        Gson gson = new Gson();
        try (FileReader reader = new FileReader(rutaArchivo)) {
            return gson.fromJson(reader, clase);
        }  catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    //GUARDAR Y LEER OBJETOS DEL FICHERO
    //public static void main(String[] args) {
        //Crear una instancia del objeto Usuario
        //Usuario usuario = new Usuario("Juan",30,"juan@example.com");

        //Ruta del archivo donde se guardara el objeto
        //String  rutaArchivo = "usuario.json";
        //Guardar el objeto Usuario en un archivo JSON
        //guardarObjetosArchivo(rutaArchivo, usuario);

        //Cargar el objeto Usuario desde el archivo JSON
        //Usuario usuarioCargado = cargarObjetoDesdeArchivo(rutaArchivo, Usuario.class);

        //if(usuarioCargado != null) {
            //System.out.println("Usuario cargado: " + usuarioCargado.nombre);
        //}
    //}

    public static void main(String[] args) {
        //LEER OBJETOS DEL FICHERO
        //Ruta del archivo donde se guardara el objeto
        String rutaArchivo = "usuario.json";

        //Cargar el objeto Usuario desde el archivo JSON
        Usuario usuarioCargado = cargarObjetoDesdeArchivo(rutaArchivo, Usuario.class);

        if (usuarioCargado != null) {
            System.out.println("Usuario cargado: " + usuarioCargado.nombre);
            System.out.println("Edad cargada: " + usuarioCargado.edad);
            System.out.println("Email cargado: " + usuarioCargado.email);
        }

        //Conseguimos que el programa lea el fichero y por tanto se modifique la salida al nombre cambiado


    }

    //Clase Usuario para los ejemplos
    static class Usuario {
        String nombre;
        int edad;
        String email;

        //constructor
        public Usuario(String nombre, int edad, String email) {
            this.nombre = nombre;
            this.edad = edad;
            this.email = email;
        }
    }
}

//Lo que esta pasando en este codigo es que a partir de un objeto usuario seleccionado, dicho objeto Usuario se guarda en un fichero(usuario.json) y luego lo lee desde el fichero imprimiendo el nombre del usuario cargado.
//Se usa static, en los metodos, para poder llamarlos directamente sin tener que crear primero un objeto de la clase. Sin embargo, en la clase Usuario, usamos static porque esta dentro de otra clase.
//El fichero usuario.json se guardara en el proyecto en el que se esta trabajando que, como no tiene ninguna carpeta delante, estara al mismo nivel que las demas carpetas como src.
