package es.uah.matcomp.mp.el3.a.ejemplo.ejercicio1.practicaD;

public class MovablePointD implements MovableD {
    //Atributos
    int x;
    int y;
    int xSpeed;
    int ySpeed;

    //Constructores
    public MovablePointD(int x, int y, int xSpeed, int ySpeed) {
        this.x = x;
        this.y = y;
        this.xSpeed = xSpeed;
        this.ySpeed = ySpeed;
    }

    @Override
    public String toString () {
        return "(" +x+ " , " +y+ ") speed(" +x+ " , " +y+ ")";
    }

    @Override
    public void moveUp () {
        y -= ySpeed;
    }

    @Override
    public void moveDown () {
        y += ySpeed;
    }

    @Override
    public void moveLeft () {
        x -= xSpeed;
    }

    @Override
    public void moveRight () {
        x += xSpeed;
    }
}
