# Ejercicio: clase Persona

Modelado en Java del concepto de persona, con tests unitarios (JUnit 5) y cobertura medida con JaCoCo. No es una aplicación de consola: la clase se verifica exclusivamente a través de sus tests.

## Enunciado

Una persona posee nombre, apellido, número de documento de identidad, año de nacimiento y edad. El constructor inicializa los atributos, y la edad no se recibe desde fuera: se calcula mediante un método a partir del año de nacimiento.

## Diagrama de clase

```mermaid
classDiagram
    class Persona {
        -String nombre
        -String apellido
        -String dni
        -int nacimiento
        -int edad
        +Persona(nombre, apellido, dni, nacimiento)
        +getNombre() String
        +getApellido() String
        +getDni() String
        +getNacimiento() int
        +getEdad() int
        -calcularEdad() int
    }
```

## Decisiones de diseño

- **`dni` es `String`, no `int`**: el DNI lleva letra y no se hacen operaciones matemáticas con él.
- **`edad` no es parámetro del constructor**: el constructor la rellena llamando al método privado `calcularEdad()`, que resta el año de nacimiento al año actual (`LocalDate`).
- **Atributos `private` + getters**: encapsulación; el estado solo se lee a través de métodos públicos.

## Cómo ejecutar los tests

```bash
mvn test
```

El informe de cobertura de JaCoCo se genera en `target/site/jacoco/index.html`.

## Tests y cobertura

Desarrollado con TDD (test en rojo → implementación → verde). Los 6 tests cubren el constructor, los cuatro getters y el cálculo de la edad — este último comparando contra el año actual para que el test no caduque.

Tests en verde en el Test Explorer de VS Code:

![Tests en verde](docs/tests-verdes.png)

Cobertura del 100 % sobre `Persona.java` (mínimo exigido: 70 %):

![Coverage al 100%](docs/coverage.png)
