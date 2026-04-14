package es.uah.matcomp.mp.el3.a.ejemplo.ejercicio1.practicaD;

public class CatD extends AnimalD {
    //Constructores
    public CatD (String name) {
        super(name);
    }

    @Override
    public void greets() {
        System.out.println("Meow");
    }

}
