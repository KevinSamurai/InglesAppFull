package com.example.app_presentar.Model;

public class Datos {
    private String nombre;
    private String apellido;
    private String apodo;
    private String colegio;
    private String genero;

    public Datos(String nombre, String apellido, String apodo, String colegio, String genero){
        this.nombre=nombre;
        this.apellido=apellido;
        this.apodo=apodo;
        this.colegio=colegio;
        this.genero=genero;
    }
    //metodo set para darle valor a las variables
    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    public void setApodo(String apodo){
        this.apodo=apodo;
    }
    public void setColegio(String colegio){
        this.colegio=colegio;
    }
    public void setGenero (String genero){
        this.genero=genero;
    }
    //metodos get para obtener el valor de las variables
    public String getNombre(){
        return nombre;
    }
    public String getApellido(){
        return apellido;
    }
    public String getApodo(){
        return apodo;
    }
    public String getColegio(){
        return colegio;
    }
    public String getGenero(){
        return genero;
    }

}
