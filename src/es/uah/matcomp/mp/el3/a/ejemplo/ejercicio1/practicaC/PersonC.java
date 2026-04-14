package es.uah.matcomp.mp.el3.a.ejemplo.ejercicio1.practicaC;

public class PersonC {
    //Atributo privado
    private String name;
    private String address;

    //Constructores
    public PersonC (String name, String address) {
        this.name = name;
        this.address = address;
    }

    public PersonC(String name) {
    }

    public PersonC() {
    }

    //Getters y setters
    public String getName () {
        return name;
    }

    public String getAddress () {
        return address;
    }

    public void setAddress (String address) {
        this.address = address;
    }

    @Override
    public String toString () {
        return "Person [name = " +name+ ", address = " +address+ "]";
    }
}
