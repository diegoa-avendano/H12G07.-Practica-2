package es.uah.matcomp.mp.el3.a.ejemplo.ejercicio1.practicaC;

public class ShapeC {
    //Atributos privado
    private String color = "red";
    private boolean filled = true;

    //Constructores
    public ShapeC () {

    }

    public ShapeC (String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }

    //Getters y Setters
    public String getColor () {
        return color;
    }

    public void setColor (String color) {
        this.color = color;
    }

    public boolean isfilled () {
        return filled;
    }

    public void setfilled (boolean filled) {
        this.filled = filled;
    }

    public String toString () {
        return "Shape [color = " +color+ ", filled = " +filled+ "]";
    }
}
