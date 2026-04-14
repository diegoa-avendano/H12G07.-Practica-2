package es.uah.matcomp.mp.el3.a.ejemplo.ejercicio2y3;

public class alumno2 {
    //Atributos
    String nombre;
    int edad;
    Nota nota2;
    String[] asignatura;

    //Constructores
    public alumno2(String nombre, int edad, Nota nota2, String[] asignatura) {
        this.nombre = nombre;
        this.edad = edad;
        this.nota2 = nota2;
        this.asignatura = asignatura;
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
    public Nota getNota() {
        return nota2;
    }
    public void setNota(Nota nota2) {
        this.nota2 = nota2;
    }
    public String[] getAsignatura() {
        return asignatura;
    }
    public void setAsignatura(String[] asignatura) {
        this.asignatura = asignatura;
    }
}
