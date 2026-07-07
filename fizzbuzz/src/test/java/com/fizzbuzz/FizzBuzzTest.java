package com.fizzbuzz;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import java.util.List;

public class FizzBuzzTest {

    @Test
    public void genera_la_secuencia_del_1_al_100() {
        FizzBuzz fizzBuzz = new FizzBuzz();

        List<String> resultado = fizzBuzz.generateSequence(100);

        assertEquals(100, resultado.size()); // hay 100 elementos
        assertEquals("1", resultado.get(0)); // el primero es "1"
        assertEquals("Fizz", resultado.get(2));
    }

    @Test
    public void devuelve_el_numero_1_como_texto_si_no_es_divisible() {
        FizzBuzz fizzBuzz = new FizzBuzz();

        String resultado = fizzBuzz.convert(1);

        assertEquals("1", resultado);
    }

    @Test
    public void devuelve_el_2_como_texto_si_no_es_divisible() {
        FizzBuzz fizzBuzz = new FizzBuzz();

        String resultado = fizzBuzz.convert(2);

        assertEquals("2", resultado);
    }

    @Test
    public void devuelve_el_3_como_Fizz() {
        FizzBuzz fizzBuzz = new FizzBuzz();

        String resultado = fizzBuzz.convert(3);

        assertEquals("Fizz", resultado);
    }

    @Test
    public void devuelve_el_13_como_Fizz() {
        FizzBuzz fizzBuzz = new FizzBuzz();

        String resultado = fizzBuzz.convert(13);

        assertEquals("Fizz", resultado);
    }

    @Test
    public void devuelve_el_5_como_Buzz() {
        FizzBuzz fizzBuzz = new FizzBuzz();

        String resultado = fizzBuzz.convert(5);

        assertEquals("Buzz", resultado);
    }

    @Test
    public void devuelve_el_52_como_Buzz() {
        FizzBuzz fizzBuzz = new FizzBuzz();

        String resultado = fizzBuzz.convert(52);

        assertEquals("Buzz", resultado);
    }

    @Test
    public void devuelve_el_15_como_FizzBuzz() {
        FizzBuzz fizzBuzz = new FizzBuzz();

        String resultado = fizzBuzz.convert(15);

        assertEquals("FizzBuzz", resultado);
    }

    @Test
    public void el_main_se_ejecuta_sin_errores() {
        App.main(new String[] {});
    }

}
