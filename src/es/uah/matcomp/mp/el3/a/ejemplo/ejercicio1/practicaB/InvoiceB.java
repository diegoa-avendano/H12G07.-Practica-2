package es.uah.matcomp.mp.el3.a.ejemplo.ejercicio1.practicaB;

public class InvoiceB {
    //Atributos privados
    private int id;
    private CustomerB customer;
    private double amount;

    //Constructores
    public InvoiceB (int id, CustomerB customer, double amount) {
        this.id = id;
        this.customer = customer;
        this.amount = amount;
    }

    //Getters y Setters
    public int getId () {
        return id;
    }

    public CustomerB getCustomer () {
        return customer;
    }

    public  void setCustomer (CustomerB customer) {
        this.customer = customer;
    }

    public double getAmount () {
        return amount;
    }

    public void setAmount (double amount) {
        this.amount = amount;
    }

    public int getCustomerId () {
        return customer.getId();
    }

    public String getCustomerName () {
        return customer.getName();
    }

    public int getCustomerDiscount () {
        return customer.getDiscount();
    }

    public double getAmountAfterDiscount () {
        return amount - (amount*customer.getDiscount()/100);
    }

    public String toString () {
        return "Invoice [ id = " +id+customer+ ", amount = " +amount+ "]";
    }
}
