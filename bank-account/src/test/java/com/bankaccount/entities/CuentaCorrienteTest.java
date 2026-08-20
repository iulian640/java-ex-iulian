package com.bankaccount.entities;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CuentaCorrienteTest {

    private static final float DELTA = 0.01f;

    private CuentaCorriente cuenta;

    @BeforeEach
    void setUp() {
        cuenta = new CuentaCorriente(1000f, 12f);
    }

    @Test
    void nace_sin_sobregiro() {
        assertEquals(0f, cuenta.getSobregiro(), DELTA);
    }

    @Test
    void retirar_dentro_del_saldo_funciona_como_en_la_cuenta_base() {
        assertTrue(cuenta.retirar(400f));

        assertEquals(600f, cuenta.getSaldo(), DELTA);
        assertEquals(0f, cuenta.getSobregiro(), DELTA);
        assertEquals(1, cuenta.getNumeroRetiros());
    }

    @Test
    void retirar_mas_del_saldo_deja_el_resto_como_sobregiro() {
        assertTrue(cuenta.retirar(1500f));

        assertEquals(0f, cuenta.getSaldo(), DELTA);
        assertEquals(500f, cuenta.getSobregiro(), DELTA);
        assertEquals(1, cuenta.getNumeroRetiros());
    }

    @Test
    void los_retiros_sucesivos_acumulan_sobregiro() {
        cuenta.retirar(1500f);
        cuenta.retirar(200f);

        assertEquals(700f, cuenta.getSobregiro(), DELTA);
        assertEquals(2, cuenta.getNumeroRetiros());
    }

    @Test
    void no_retira_cantidades_que_no_son_positivas() {
        assertFalse(cuenta.retirar(-100f));

        assertEquals(1000f, cuenta.getSaldo(), DELTA);
        assertEquals(0f, cuenta.getSobregiro(), DELTA);
    }

    @Test
    void consignar_sin_sobregiro_suma_al_saldo() {
        assertTrue(cuenta.consignar(500f));

        assertEquals(1500f, cuenta.getSaldo(), DELTA);
        assertEquals(1, cuenta.getNumeroConsignaciones());
    }

    @Test
    void consignar_con_sobregiro_lo_reduce_sin_tocar_el_saldo() {
        cuenta.retirar(1500f);

        cuenta.consignar(300f);

        assertEquals(200f, cuenta.getSobregiro(), DELTA);
        assertEquals(0f, cuenta.getSaldo(), DELTA);
    }

    @Test
    void consignar_mas_que_el_sobregiro_lo_cancela_y_el_resto_va_al_saldo() {
        cuenta.retirar(1500f);

        cuenta.consignar(800f);

        assertEquals(0f, cuenta.getSobregiro(), DELTA);
        assertEquals(300f, cuenta.getSaldo(), DELTA);
    }

    @Test
    void consignar_justo_el_sobregiro_lo_deja_a_cero() {
        cuenta.retirar(1500f);

        cuenta.consignar(500f);

        assertEquals(0f, cuenta.getSobregiro(), DELTA);
        assertEquals(0f, cuenta.getSaldo(), DELTA);
    }

    @Test
    void cada_consignacion_cuenta_aunque_vaya_al_sobregiro() {
        cuenta.retirar(1500f);

        cuenta.consignar(100f);
        cuenta.consignar(100f);

        assertEquals(2, cuenta.getNumeroConsignaciones());
    }

    @Test
    void no_consigna_cantidades_que_no_son_positivas() {
        assertFalse(cuenta.consignar(0f));

        assertEquals(1000f, cuenta.getSaldo(), DELTA);
        assertEquals(0, cuenta.getNumeroConsignaciones());
    }

    @Test
    void el_extracto_aplica_el_interes_de_la_cuenta_base() {
        cuenta.extractoMensual();

        assertEquals(1010f, cuenta.getSaldo(), DELTA);
    }

    @Test
    void imprimir_muestra_tambien_el_sobregiro() {
        cuenta.retirar(1500f);

        String texto = cuenta.imprimir();

        assertTrue(texto.contains("Saldo:"));
        assertTrue(texto.contains("Comisión mensual:"));
        assertTrue(texto.contains("Transacciones: 1"));
        assertTrue(texto.contains("Sobregiro: 500"));
    }
}
