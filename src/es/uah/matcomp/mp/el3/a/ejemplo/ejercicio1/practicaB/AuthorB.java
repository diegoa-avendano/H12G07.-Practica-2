package es.uah.matcomp.mp.el3.a.ejemplo.ejercicio1.practicaB;

public class AuthorB {
    //Atributos privados
    private String name;
    private String email;

    //Constructores
    public AuthorB (String name, String email) {
        this.name = name;
        this.email = email;
    }

    //Getters y setters
    public String getName () {
        return name;
    }

    public String getEmail () {
        return email;
    }

    public void setEmail (String email) {
        this.email = email;
    }

    public String toString () {
        return "Author [ name = " +name+ ", email = " +email+ "]";
    }

}
