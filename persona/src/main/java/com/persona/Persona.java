package com.persona;

import java.time.LocalDate;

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
        this.edad = calcularEdad();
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

    public int getEdad() {
        return edad;
    }

    private int calcularEdad() {
        return LocalDate.now().getYear() - nacimiento;
    }
}
