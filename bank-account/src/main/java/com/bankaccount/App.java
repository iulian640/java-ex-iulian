package com.bankaccount;

import java.util.List;

import com.bankaccount.entities.Cuenta;
import com.bankaccount.entities.CuentaAhorros;
import com.bankaccount.entities.CuentaCorriente;

public class App {

    public static void main(String[] args) {
        CuentaAhorros ahorros = new CuentaAhorros(15000f, 6f);
        ahorros.consignar(2000f);
        ahorros.retirar(500f);
        ahorros.retirar(500f);
        ahorros.retirar(500f);
        ahorros.retirar(500f);
        ahorros.retirar(500f);

        CuentaCorriente corriente = new CuentaCorriente(1000f, 6f);
        corriente.retirar(1500f);
        corriente.consignar(300f);

        for (Cuenta cuenta : List.of(ahorros, corriente)) {
            cuenta.extractoMensual();
            System.out.println(cuenta.getClass().getSimpleName());
            System.out.println(cuenta.imprimir());
            System.out.println();
        }
    }
}
