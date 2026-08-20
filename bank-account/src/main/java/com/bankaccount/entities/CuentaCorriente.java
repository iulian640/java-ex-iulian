package com.bankaccount.entities;

public class CuentaCorriente extends Cuenta {

    private float sobregiro = 0;

    public CuentaCorriente(float saldo, float tasaAnual) {
        super(saldo, tasaAnual);
    }

    @Override
    public boolean retirar(float cantidad) {
        if (cantidad <= 0) {
            return false;
        }
        if (cantidad <= saldo) {
            return super.retirar(cantidad);
        }
        sobregiro += cantidad - saldo;
        saldo = 0;
        numeroRetiros++;
        return true;
    }

    @Override
    public boolean consignar(float cantidad) {
        if (cantidad <= 0) {
            return false;
        }
        if (sobregiro == 0) {
            return super.consignar(cantidad);
        }
        float sobrante = cantidad - sobregiro;
        sobregiro = Math.max(0, sobregiro - cantidad);
        numeroConsignaciones++;
        if (sobrante > 0) {
            saldo += sobrante;
        }
        return true;
    }

    @Override
    public void extractoMensual() {
        super.extractoMensual();
    }

    @Override
    public String imprimir() {
        return String.format("Saldo: %.2f%nComisión mensual: %.2f%nTransacciones: %d%nSobregiro: %.2f",
                saldo, comisionMensual, getNumeroTransacciones(), sobregiro);
    }

    public float getSobregiro() {
        return sobregiro;
    }
}
