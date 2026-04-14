package es.uah.matcomp.mp.el3.a.ejemplo.ejercicio1.practicaA;

public class RectangleA {
    //Atributos privados
    private float length = 1.0f;
    private float width = 1.0f;

    // Constructors
    public RectangleA() {
    }

    public RectangleA(float length, float width) {  // 2nd constructor
        this.length = length;
        this.width = width;
    }

    //Getters y Setters
    public float getLength() {
        return length;
    }

    public float getWidth() {
        return width;
    }

    public void setLength(float length) {
        this.length = length;
    }

    public void setWidth(float width) {
        this.width = width;
    }

    public double getArea() {
        return length * width;
    }

    public double getPerimeter() {
        return 2*length + 2*width;
    }

    @Override
    public String toString () {
        return "Rectangle [length = " +length+ ", width =" +width+ "]";
    }

}
