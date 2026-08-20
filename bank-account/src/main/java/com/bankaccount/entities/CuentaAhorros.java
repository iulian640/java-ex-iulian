package com.bankaccount.entities;

public class CuentaAhorros extends Cuenta {

    private static final float SALDO_MINIMO_ACTIVA = 10000f;
    private static final int RETIROS_SIN_COMISION = 4;
    private static final float COMISION_POR_RETIRO_EXTRA = 1000f;

    private boolean activa;

    public CuentaAhorros(float saldo, float tasaAnual) {
        super(saldo, tasaAnual);
        actualizarEstado();
    }

    @Override
    public boolean consignar(float cantidad) {
        if (!activa) {
            return false;
        }
        return super.consignar(cantidad);
    }

    @Override
    public boolean retirar(float cantidad) {
        if (!activa) {
            return false;
        }
        return super.retirar(cantidad);
    }

    @Override
    public void extractoMensual() {
        int retirosExtra = numeroRetiros - RETIROS_SIN_COMISION;
        if (retirosExtra > 0) {
            comisionMensual += retirosExtra * COMISION_POR_RETIRO_EXTRA;
        }
        super.extractoMensual();
        actualizarEstado();
    }

    @Override
    public String imprimir() {
        return String.format("Saldo: %.2f%nComisión mensual: %.2f%nTransacciones: %d",
                saldo, comisionMensual, getNumeroTransacciones());
    }

    public boolean estaActiva() {
        return activa;
    }

    private void actualizarEstado() {
        activa = saldo >= SALDO_MINIMO_ACTIVA;
    }
}
