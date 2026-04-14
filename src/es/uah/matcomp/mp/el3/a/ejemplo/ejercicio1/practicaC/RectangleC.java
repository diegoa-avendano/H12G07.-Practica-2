package es.uah.matcomp.mp.el3.a.ejemplo.ejercicio1.practicaC;

public class RectangleC extends ShapeC {
    //Atributos privados
    private double width = 1.0;
    private double length = 1.0;

    //Constructores
    public RectangleC () {

    }

    public RectangleC (double width, double length) {
        this.width = width;
        this.length = length;
    }

    public RectangleC (double width, double length, String color, boolean filled) {
        super (color, filled);
        this.width = width;
        this.length = length;
    }

    //Getters y Setters
    public double getWidth () {
        return width;
    }

    public void setWidth (double width) {
        this.width = width;
    }

    public double getLength () {
        return length;
    }

    public void setLength (double length) {
        this.length = length;
    }

    public double getArea () {
        return length * width;
    }

    public double getPerimeter () {
        return 2*width + 2*length;
    }

    @Override
    public String toString () {
        return "Rectangle [" +super.toString()+ ", width = " +width+ ", length = " +length+ "]";
    }
}
