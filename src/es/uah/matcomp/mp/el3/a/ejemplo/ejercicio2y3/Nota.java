package es.uah.matcomp.mp.el3.a.ejemplo.ejercicio2y3;

public class Nota {
    //Atributos
    double nota;
    String asignatura;

    //Constructores
    public Nota(double nota, String asignatura) {
        this.nota = nota;
        this.asignatura = asignatura;
    }

    //Getters y setters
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

}
