package com.persona;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;

public class PersonaTest {

    @Test
    void constructorGuardaElNombre() {
        Persona p = new Persona("Antonio", "García", "12345678Z", 1990);
        assertEquals("Antonio", p.getNombre());
    }

    @Test
    void constructorGuardaElApellido() {
        Persona p = new Persona("Antonio", "García", "12345678Z", 1990);
        assertEquals("García", p.getApellido());
    }

    @Test
    void constructorGuardaElDNI() {
        Persona p = new Persona("Antonio", "García", "12345678Z", 1990);
        assertEquals("12345678Z", p.getDni());
    }

    @Test
    void constructorGuardaElNacimiento() {
        Persona p = new Persona("Antonio", "García", "12345678Z", 1990);
        assertEquals(1990, p.getNacimiento());
    }

    @Test
    void elMetodoCalculaLaEdad() {
        Persona p = new Persona("Antonio", "García", "12345678Z", 1990);
        assertEquals(LocalDate.now().getYear() - 1990, p.getEdad());
    }

}