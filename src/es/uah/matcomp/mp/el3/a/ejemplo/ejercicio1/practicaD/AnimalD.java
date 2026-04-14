package es.uah.matcomp.mp.el3.a.ejemplo.ejercicio1.practicaD;

public abstract class AnimalD {
    //Atributos privados
    private String name;

    //Constructores
    public AnimalD (String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }

    abstract void greets ();

}
