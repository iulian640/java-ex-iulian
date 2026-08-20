package com.bankaccount.entities;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class CuentaTest {

    private static final float DELTA = 0.01f;

    private Cuenta cuenta;

    @BeforeEach
    void setUp() {
        cuenta = new Cuenta(1000f, 12f);
    }

    @Test
    void nace_con_el_saldo_y_la_tasa_del_constructor() {
        assertEquals(1000f, cuenta.getSaldo(), DELTA);
        assertEquals(12f, cuenta.getTasaAnual(), DELTA);
    }

    @Test
    void nace_sin_movimientos_ni_comision() {
        assertEquals(0, cuenta.getNumeroConsignaciones());
        assertEquals(0, cuenta.getNumeroRetiros());
        assertEquals(0f, cuenta.getComisionMensual(), DELTA);
    }

    @Test
    void consignar_suma_al_saldo_y_cuenta_la_operacion() {
        assertTrue(cuenta.consignar(500f));

        assertEquals(1500f, cuenta.getSaldo(), DELTA);
        assertEquals(1, cuenta.getNumeroConsignaciones());
    }

    @ParameterizedTest
    @ValueSource(floats = {0f, -100f})
    void no_consigna_cantidades_que_no_son_positivas(float cantidad) {
        assertFalse(cuenta.consignar(cantidad));

        assertEquals(1000f, cuenta.getSaldo(), DELTA);
        assertEquals(0, cuenta.getNumeroConsignaciones());
    }

    @Test
    void retirar_resta_del_saldo_y_cuenta_la_operacion() {
        assertTrue(cuenta.retirar(400f));

        assertEquals(600f, cuenta.getSaldo(), DELTA);
        assertEquals(1, cuenta.getNumeroRetiros());
    }

    @Test
    void no_permite_retirar_mas_dinero_del_que_hay() {
        assertFalse(cuenta.retirar(1500f));

        assertEquals(1000f, cuenta.getSaldo(), DELTA);
        assertEquals(0, cuenta.getNumeroRetiros());
    }

    @Test
    void permite_retirar_exactamente_todo_el_saldo() {
        assertTrue(cuenta.retirar(1000f));

        assertEquals(0f, cuenta.getSaldo(), DELTA);
    }

    @ParameterizedTest
    @ValueSource(floats = {0f, -50f})
    void no_retira_cantidades_que_no_son_positivas(float cantidad) {
        assertFalse(cuenta.retirar(cantidad));

        assertEquals(1000f, cuenta.getSaldo(), DELTA);
    }

    @Test
    void el_interes_mensual_es_la_doceava_parte_de_la_tasa_anual() {
        cuenta.calcularInteresMensual();

        assertEquals(1010f, cuenta.getSaldo(), DELTA);
    }

    @Test
    void el_extracto_resta_la_comision_y_despues_aplica_el_interes() {
        cuenta.extractoMensual();

        assertEquals(1010f, cuenta.getSaldo(), DELTA);
    }

    @Test
    void las_transacciones_suman_consignaciones_y_retiros() {
        cuenta.consignar(100f);
        cuenta.retirar(50f);

        assertEquals(2, cuenta.getNumeroTransacciones());
    }

    @Test
    void imprimir_muestra_todos_los_atributos() {
        String texto = cuenta.imprimir();

        assertTrue(texto.contains("Saldo: 1000"));
        assertTrue(texto.contains("Consignaciones: 0"));
        assertTrue(texto.contains("Retiros: 0"));
        assertTrue(texto.contains("Tasa anual: 12"));
        assertTrue(texto.contains("Comisión mensual: 0"));
    }
}
