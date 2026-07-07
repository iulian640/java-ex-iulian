package com.persona;

public class Persona {

    private String nombre;
    private String apellido;
    private String dni;
    private int nacimiento;
    private int edad;

    public Persona(String nombre, String apellido, String dni, int nacimiento) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.nacimiento = nacimiento;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getDni() {
        return dni;
    }

    public int getNacimiento() {
        return nacimiento;
    }

}
