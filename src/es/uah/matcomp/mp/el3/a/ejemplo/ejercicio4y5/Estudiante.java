package es.uah.matcomp.mp.el3.a.ejemplo.ejercicio4y5;

public class Estudiante {
    //Atributos
    String nombre;
    String apellido;
    int edad;

    //Constructores
    public Estudiante(String nombre, String apellido, int edad) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
    }

    //Getters y Setters
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getApellido() {
        return apellido;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }
    @Override
    public String toString() {//muestra por pantalla
        return "Nombre y Apellidos: " + nombre + " " + apellido + ", edad: " + edad;
    }
}
