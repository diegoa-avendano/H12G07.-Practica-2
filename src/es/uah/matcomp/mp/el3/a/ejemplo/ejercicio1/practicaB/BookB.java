package es.uah.matcomp.mp.el3.a.ejemplo.ejercicio1.practicaB;

public class BookB {
    //Atributos privados
    private String isbn;
    private String name;
    private AuthorB author;
    private double price;
    private int qty = 0;

    //Constructores
    public BookB (String isbn, String name, AuthorB author, double price) {
        this.isbn = isbn;
        this.name = name;
        this.author = author;
        this.price = price;
    }

    public BookB (String isbn, String name, AuthorB author, double price, int qty) {
        this.isbn = isbn;
        this.name = name;
        this.author = author;
        this.price = price;
        this.qty = qty;
    }

    //Getters y Setters
    public String getIsbn () {
        return isbn;
    }

    public String getName () {
        return name;
    }

    public AuthorB getAuthor () {
        return author;
    }

    public double getPrice () {
        return price;
    }

    public void setPrice (double price) {
        this.price = price;
    }

    public int getQty () {
        return qty;
    }

    public void setQty (int qty) {
        this.qty = qty;
    }

    public String getAuthorname () {
        return author.getName();
    }

    public String toString () {
        return "Book [(isbn = " +isbn+ ", name = " +name+ ", " +author+ ", price = " +price+ ", qty = " +qty+ ")]";
    }
}
