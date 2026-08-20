package com.bankaccount.entities;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class HerenciaTest {

    private static final float DELTA = 0.01f;

    private List<Cuenta> lasTresCuentas() {
        return List.of(
                new Cuenta(20000f, 12f),
                new CuentaAhorros(20000f, 12f),
                new CuentaCorriente(20000f, 12f));
    }

    @Test
    void las_dos_hijas_son_cuentas() {
        assertInstanceOf(Cuenta.class, new CuentaAhorros(1000f, 12f));
        assertInstanceOf(Cuenta.class, new CuentaCorriente(1000f, 12f));
    }

    @Test
    void cualquier_cuenta_responde_a_las_operaciones_basicas() {
        for (Cuenta cuenta : lasTresCuentas()) {
            assertTrue(cuenta.consignar(1000f));
            assertTrue(cuenta.retirar(500f));
            assertNotNull(cuenta.imprimir());
        }
    }

    @Test
    void el_extracto_aplica_el_interes_en_toda_la_jerarquia() {
        for (Cuenta cuenta : lasTresCuentas()) {
            cuenta.extractoMensual();

            assertEquals(20200f, cuenta.getSaldo(), DELTA);
        }
    }

    @Test
    void cada_cuenta_imprime_su_propia_informacion() {
        Cuenta base = new Cuenta(20000f, 12f);
        Cuenta ahorros = new CuentaAhorros(20000f, 12f);
        Cuenta corriente = new CuentaCorriente(20000f, 12f);

        assertTrue(base.imprimir().contains("Tasa anual:"));
        assertTrue(ahorros.imprimir().contains("Transacciones:"));
        assertTrue(corriente.imprimir().contains("Sobregiro:"));
    }
}
