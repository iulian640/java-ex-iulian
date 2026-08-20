package com.bankaccount.entities;

public class Cuenta {

    private static final float MESES_DEL_ANIO = 12f;
    private static final float PORCENTAJE = 100f;

    protected float saldo;
    protected int numeroConsignaciones = 0;
    protected int numeroRetiros = 0;
    protected float tasaAnual;
    protected float comisionMensual = 0;

    public Cuenta(float saldo, float tasaAnual) {
        this.saldo = saldo;
        this.tasaAnual = tasaAnual;
    }

    public boolean consignar(float cantidad) {
        if (cantidad <= 0) {
            return false;
        }
        saldo += cantidad;
        numeroConsignaciones++;
        return true;
    }

    public boolean retirar(float cantidad) {
        if (cantidad <= 0 || cantidad > saldo) {
            return false;
        }
        saldo -= cantidad;
        numeroRetiros++;
        return true;
    }

    public void calcularInteresMensual() {
        float tasaMensual = tasaAnual / MESES_DEL_ANIO / PORCENTAJE;
        saldo += saldo * tasaMensual;
    }

    public void extractoMensual() {
        saldo -= comisionMensual;
        calcularInteresMensual();
    }

    public String imprimir() {
        return String.format("Saldo: %.2f%nConsignaciones: %d%nRetiros: %d%n"
                + "Tasa anual: %.2f%nComisión mensual: %.2f",
                saldo, numeroConsignaciones, numeroRetiros, tasaAnual, comisionMensual);
    }

    public float getSaldo() {
        return saldo;
    }

    public int getNumeroConsignaciones() {
        return numeroConsignaciones;
    }

    public int getNumeroRetiros() {
        return numeroRetiros;
    }

    public float getTasaAnual() {
        return tasaAnual;
    }

    public float getComisionMensual() {
        return comisionMensual;
    }

    public int getNumeroTransacciones() {
        return numeroConsignaciones + numeroRetiros;
    }
}
