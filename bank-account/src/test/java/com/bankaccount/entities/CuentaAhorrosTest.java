package com.bankaccount.entities;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CuentaAhorrosTest {

    private static final float DELTA = 0.01f;

    private CuentaAhorros cuentaActiva() {
        return new CuentaAhorros(15000f, 12f);
    }

    private CuentaAhorros cuentaInactiva() {
        return new CuentaAhorros(5000f, 12f);
    }

    @Test
    void esta_activa_si_el_saldo_llega_al_minimo() {
        assertTrue(cuentaActiva().estaActiva());
    }

    @Test
    void esta_activa_justo_en_el_saldo_minimo() {
        assertTrue(new CuentaAhorros(10000f, 12f).estaActiva());
    }

    @Test
    void esta_inactiva_si_el_saldo_no_llega_al_minimo() {
        assertFalse(cuentaInactiva().estaActiva());
    }

    @Test
    void una_cuenta_activa_admite_consignaciones() {
        CuentaAhorros cuenta = cuentaActiva();

        assertTrue(cuenta.consignar(1000f));
        assertEquals(16000f, cuenta.getSaldo(), DELTA);
    }

    @Test
    void una_cuenta_inactiva_no_admite_consignaciones() {
        CuentaAhorros cuenta = cuentaInactiva();

        assertFalse(cuenta.consignar(1000f));
        assertEquals(5000f, cuenta.getSaldo(), DELTA);
        assertEquals(0, cuenta.getNumeroConsignaciones());
    }

    @Test
    void una_cuenta_activa_admite_retiros() {
        CuentaAhorros cuenta = cuentaActiva();

        assertTrue(cuenta.retirar(1000f));
        assertEquals(14000f, cuenta.getSaldo(), DELTA);
    }

    @Test
    void una_cuenta_inactiva_no_admite_retiros() {
        CuentaAhorros cuenta = cuentaInactiva();

        assertFalse(cuenta.retirar(1000f));
        assertEquals(5000f, cuenta.getSaldo(), DELTA);
        assertEquals(0, cuenta.getNumeroRetiros());
    }

    @Test
    void sigue_respetando_el_limite_de_saldo_al_retirar() {
        CuentaAhorros cuenta = cuentaActiva();

        assertFalse(cuenta.retirar(20000f));
    }

    @Test
    void hasta_cuatro_retiros_no_generan_comision() {
        CuentaAhorros cuenta = cuentaActiva();
        for (int i = 0; i < 4; i++) {
            cuenta.retirar(100f);
        }

        cuenta.extractoMensual();

        assertEquals(0f, cuenta.getComisionMensual(), DELTA);
    }

    @Test
    void cada_retiro_por_encima_de_cuatro_cuesta_mil() {
        CuentaAhorros cuenta = cuentaActiva();
        for (int i = 0; i < 6; i++) {
            cuenta.retirar(100f);
        }

        cuenta.extractoMensual();

        assertEquals(2000f, cuenta.getComisionMensual(), DELTA);
    }

    @Test
    void el_extracto_cobra_la_comision_y_aplica_el_interes() {
        CuentaAhorros cuenta = new CuentaAhorros(20000f, 12f);
        for (int i = 0; i < 5; i++) {
            cuenta.retirar(1000f);
        }

        cuenta.extractoMensual();

        assertEquals(14140f, cuenta.getSaldo(), DELTA);
    }

    @Test
    void el_extracto_desactiva_la_cuenta_si_el_saldo_baja_del_minimo() {
        CuentaAhorros cuenta = new CuentaAhorros(10500f, 12f);
        cuenta.retirar(1000f);

        cuenta.extractoMensual();

        assertFalse(cuenta.estaActiva());
    }

    @Test
    void el_extracto_mantiene_activa_la_cuenta_si_el_saldo_aguanta() {
        CuentaAhorros cuenta = cuentaActiva();

        cuenta.extractoMensual();

        assertTrue(cuenta.estaActiva());
    }

    @Test
    void imprimir_muestra_saldo_comision_y_transacciones() {
        CuentaAhorros cuenta = cuentaActiva();
        cuenta.consignar(1000f);
        cuenta.retirar(500f);

        String texto = cuenta.imprimir();

        assertTrue(texto.contains("Saldo:"));
        assertTrue(texto.contains("Comisión mensual:"));
        assertTrue(texto.contains("Transacciones: 2"));
    }
}
