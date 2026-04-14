package es.uah.matcomp.mp.el3.a.ejemplo.ejercicio1.practicaD;

public class DogD extends AnimalD {
    //Constructores
    public DogD (String name) {
        super(name);
    }

    @Override
    public void greets () {
        System.out.println("Woof");
    }

    public void greets (DogD another) {
        System.out.println("Woooof");
    }

}
