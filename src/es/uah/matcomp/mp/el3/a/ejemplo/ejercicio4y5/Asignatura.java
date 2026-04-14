package es.uah.matcomp.mp.el3.a.ejemplo.ejercicio4y5;

public class Asignatura {
    //Atributos
    String asignatura;
    //Ejercicio 3
    Estudiante[] estudiantes;//array

    //Constructores
    public Asignatura(String asignatura, Estudiante[] estudiantes) {
        this.asignatura = asignatura;
        this.estudiantes = estudiantes;
    }
    //Getters y setters
    public String getAsignatura() {
        return asignatura;
    }
    public void setAsignatura(String asignatura) {
        this.asignatura = asignatura;
    }
    //arrays
    public Estudiante[] getEstudiantes() {
        return estudiantes;
    }
    public void setEstudiantes(Estudiante[] estudiantes) {
        this.estudiantes = estudiantes;
    }
}
