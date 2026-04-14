public class Ejercicio1_2 {

    // Metodo A que llama al metodo B
    public static void metodoA() {
        System.out.println("Enter metodoA()");
        metodoB();
        System.out.println("Exit metodoA()");
    }

    // Metodo B que llama el matodo C
    public static void metodoB() {
        System.out.println("Enter metodoB()");
        metodoC();
        System.out.println("Exit metodoB()");
    }

    // Metodo C que llama al metodo D
    public static void metodoC() {
        System.out.println("Enter metodoC()");
        metodoD();
        System.out.println("Exit metodoC()");
    }

    // Metodo D
    public static void metodoD() {
        System.out.println("Enter metodoD()");
        System.out.println(1/0); // Modifica metodoD() para que muestre un error
        System.out.println("Exit metodoD()");
    }
}