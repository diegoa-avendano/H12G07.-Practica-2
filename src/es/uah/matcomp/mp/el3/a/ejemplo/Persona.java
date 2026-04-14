package es.uah.matcomp.mp.el3.a.ejemplo;

public class Persona {
    //Atributos privados
    private String nombre = "John Doe";
    private int edad = 18;

    //Constructores
    public Persona(String nombre, int edad) {//constructor añadido para que el codigo funcione
        this.nombre = nombre;
        this.edad = edad;
    }

    //Getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
}
