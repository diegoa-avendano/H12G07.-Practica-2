package es.uah.matcomp.mp.el3.a.ejemplo.ejercicio1.practicaB;

import es.uah.matcomp.mp.el3.a.ejemplo.GsonUtilEjemplo;

public class MainCustomerInvoice {
    public static void main(String[] args) {
        //Comprueba si faltan argumentos
        if(args.length < 2) {
            System.out.println("Faltan argumentos");
            return;
        }
        //Recorre e imprime argumentos
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < args.length; i++)
            sb.append("Argumento " + i +": " +args[i] + "\n");
        System.out.println("Argumentos: \n" + sb);

        String operacion = args[0];
        String fichero = args[1];

        if (operacion.equals("init")) {
            //crea customer
            CustomerB customer = new CustomerB(4567,"Evaristo",30);
            //crea invoice con customer
            InvoiceB invoice = new InvoiceB(7382, customer,12);
            //Guardar el objeto en un archivo JSON
            GsonUtilEjemplo.guardarObjetoEnArchivo(fichero, invoice);
            System.out.println("Fichero cargado: " + fichero);
        } else if (operacion.equals("show")) {
            //Cargar el objeto desde el archivo JSON
            InvoiceB invoice = GsonUtilEjemplo.cargarObjetoDesdeArchivo(fichero, InvoiceB.class);
            if (invoice != null) {
                System.out.println("Id: " + invoice.getId());
                System.out.println("Customer´s id: " + invoice.getCustomer().getId());
                System.out.println("customer´s name: " + invoice.getCustomer().getName());
                System.out.println("Discount: " + invoice.getCustomer().getDiscount());
                System.out.println("Amount: " + invoice.getAmount());
                System.out.println("Amount after discount: " + invoice.getAmountAfterDiscount());
            }
        }

    }
}
