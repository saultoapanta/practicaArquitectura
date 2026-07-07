
package com.mycompany.practicaarquitectura.modelo;

public class Main {
    public static void main(String[] args) {
        //objeto pais
        
        Pais p=new Pais();
        p.setNombre("Ecuador");
        p.setCapital("Quito");
        
        //objeto de direccion
        Direccion d = new Direccion();
        d.setCalle("rio blanco");
        d.setCiudad("Ibarra");
        d.setCodPostal(10010);
        d.setPais(p);
        System.out.print(d.toString());
        
    }
}
