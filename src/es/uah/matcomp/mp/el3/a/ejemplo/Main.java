package es.uah.matcomp.mp.el3.a.ejemplo;

import com.google.gson.Gson;

public class Main {
    public static void main(String[] args) {
        Gson gson = new Gson();//creamos objeto JSON
        Persona p = new Persona("Antonio Moratilla", 97);//creamos nueva persona
        String json = gson.toJson(p);//convertir objeto en JSON
        System.out.println(json);//Imprimir por pantalla
    }
}
