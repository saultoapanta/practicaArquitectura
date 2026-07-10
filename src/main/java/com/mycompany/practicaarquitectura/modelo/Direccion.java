package com.mycompany.practicaarquitectura.modelo;

public class Direccion {
    private String calle;
    private String ciudad;
    private int coDpostal;
    private Pais pais;
    public Direccion() {
    }

    public Direccion(String calle, String ciudad, int coDpostal, Pais pais) {
        this.calle = calle;
        this.ciudad = ciudad;
        this.coDpostal = coDpostal;
        this.pais = pais;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public int getCoDpostal() {
        return coDpostal;
    }

    public void setCoDpostal(int coDpostal) {
        this.coDpostal = coDpostal;
    }

    public Pais getPais() {
        return pais;
    }

    public void setPais(Pais pais) {
        this.pais = pais;
    }

    @Override
    public String toString() {
        return  "Calle:" + calle +"\n"+ 
                "Ciudad:" + ciudad +"\n"+  
                "Código Postal:" + coDpostal +"\n"+ 
                "País:" + pais.getNombre();
    }

    
    }
    

