package com.mycompany.practicaarquitectura.modelo;

public class Pais {
    private int idPais;
    private String nombre;
    private String capital;

    public Pais() {
    }

    public int getIdPais() {
        return idPais;
    }

    public void setIdPais(int idPais) {
        this.idPais = idPais;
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

//    @Override
//    public String toString() {
//        return "---Pais---{" + "nombre=" + nombre + ", capital=" + capital + '}';
//    }
    
    @Override
    public String toString() {
        return this.getNombre();
    }
   
   
    
}
