package es.uah.matcomp.mp.el3.a.ejemplo.ejercicio1.practicaA;

import es.uah.matcomp.mp.el3.a.ejemplo.GsonUtilEjemplo;

public class MainEmployee {
    public static void main(String[] args) {
        //Comprueba si faltan argumentos
        if(args.length < 2) {
            System.out.println("Faltan argumentos");
            return;
        }

        //Recorre e imprime los argumentos
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < args.length; i++)
            sb.append("Argumento " + i +": " +args[i] + "\n");
        System.out.println("Argumentos: \n" + sb);

        String operacion = args[0];
        String fichero = args[1];

        if (operacion.equals("init")) {
            //crea nuevo objeto employee
            EmployeeA employee = new EmployeeA(99,"Roberto","Mendez",1200);
            //Guardar el objeto en un archivo JSON
            GsonUtilEjemplo.guardarObjetoEnArchivo(fichero, employee);
            System.out.println("Fichero cargado: " + fichero);
        } else if (operacion.equals("show")) {
            //Cargar el objeto desde el archivo JSON
            EmployeeA employee = GsonUtilEjemplo.cargarObjetoDesdeArchivo(fichero, EmployeeA.class);
            if (employee != null) {
                System.out.println("Id: " + employee.getId());
                System.out.println("First Name: " + employee.getFirstName());
                System.out.println("Last Name: " + employee.getLastName());
                System.out.println("Salary: " + employee.getSalary());
                System.out.println("Annual Salary: " + employee.getAnnualSalary());
            }
        }

    }
}
