package es.uah.matcomp.mp.el3.a.ejemplo.ejercicio;

public class Alumno {
    //Atributos
    String nombre;
    int edad;
    double nota;
    String asignatura;
    String comportamiento;

    //Constructores
    public Alumno(String nombre, int edad, double nota, String asignatura, String comportamiento) {
        this.nombre = nombre;
        this.edad = edad;
        this.nota = nota;
        this.asignatura = asignatura;
        this.comportamiento = comportamiento;
    }

    //Getters y Setters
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
    public double getNota() {
        return nota;
    }
    public void setNota(double nota) {
        this.nota = nota;
    }
    public String getAsignatura() {
        return asignatura;
    }
    public void setAsignatura(String asignatura) {
        this.asignatura = asignatura;
    }
    public String getComportamiento() {
        return comportamiento;
    }
    public void setComportamiento(String comportamiento) {
        this.comportamiento = comportamiento;
    }
}
