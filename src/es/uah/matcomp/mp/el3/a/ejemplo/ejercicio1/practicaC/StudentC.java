package es.uah.matcomp.mp.el3.a.ejemplo.ejercicio1.practicaC;

public class StudentC extends PersonC {
    //Atributos privados
    private String program;
    private int year;
    private double fee;

    //Constructores
    public StudentC (String name, String address, String program, int year, double fee) {
        super(name, address);
        this.program = program;
        this.year = year;
        this.fee = fee;
    }

    //Getters y Setters
    public String getProgram () {
            return program;
        }

    public void setProgram (String program) {
            this.program = program;
        }

    public int getYear () {
        return year;
    }

    public void setYear (int year) {
        this.year = year;
    }

    public double getFee () {
        return fee;
    }

    public void setFee (double fee) {
        this.fee = fee;
    }

    @Override
    public String toString () {
        return "Student [" +super.toString()+ ", program = " +program+ ", year = " +year+ ", fee = " +fee+ "]";
    }
}
