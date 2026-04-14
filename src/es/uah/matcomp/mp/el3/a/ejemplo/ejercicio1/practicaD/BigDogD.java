package es.uah.matcomp.mp.el3.a.ejemplo.ejercicio1.practicaD;

public class BigDogD extends DogD {
    //constructores
    public BigDogD (String name) {
        super (name);
    }

    @Override
    public void greets () {
        System.out.println("Wooow");
    }

    @Override
    public void greets (DogD another) {
        System.out.println("Woooooow");
    }

    public void greets (BigDogD another) {
        System.out.println("Wooooooooow");
    }

}
