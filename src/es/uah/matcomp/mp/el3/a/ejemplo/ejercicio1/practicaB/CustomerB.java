package es.uah.matcomp.mp.el3.a.ejemplo.ejercicio1.practicaB;

public class CustomerB {
    //Atributos privados
    private int id;
    private String name;
    private int discount;

    //Constructores
    public CustomerB (int id, String name, int discount) {
        this.id = id;
        this.name = name;
        this.discount = discount;
    }

    //Getters y Setters
    public int getId () {
        return id;
    }

    public String getName () {
        return name;
    }

    public int getDiscount () {
        return discount;
    }

    public void setDiscount (int discount) {
        this.discount = discount;
    }

    public String toString () {
        return name+ " (" +id+ ")(" +discount+ " %)";
    }
}
