
package com.mycompany.practicaarquitectura.modelo;

public class Pais {
   private String nombre;
   private String capital;

    public Pais() {
    }

    public Pais(String nombre, String capital) {
        this.nombre = nombre;
        this.capital = capital;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCapital() {
        return capital;
    }

    public void setCapital(String capital) {
        this.capital = capital;
    }

    @Override
    public String toString() {
        return "---Pais---" + "\nnombre: " + nombre + "\n capital: " + capital;
    }
   
   
}
