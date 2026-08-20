package com.bankaccount;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;

class AppTest {

    @Test
    void la_demostracion_imprime_el_extracto_de_las_dos_cuentas() {
        PrintStream original = System.out;
        ByteArrayOutputStream capturado = new ByteArrayOutputStream();
        System.setOut(new PrintStream(capturado, true, StandardCharsets.UTF_8));

        try {
            App.main(new String[0]);
        } finally {
            System.setOut(original);
        }

        String salida = capturado.toString(StandardCharsets.UTF_8);
        assertTrue(salida.contains("CuentaAhorros"));
        assertTrue(salida.contains("CuentaCorriente"));
        assertTrue(salida.contains("Sobregiro:"));
    }
}
