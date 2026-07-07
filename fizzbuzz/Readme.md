# Kata FizzBuzz — Java + TDD

Kata clásica de FizzBuzz resuelta con **Test-Driven Development**: cada regla nace de un test en rojo que la implementación pone en verde, ciclo a ciclo.

## El ejercicio

Escribe un programa que convierta los números del 1 al 100 según estas normas:

**Etapa 1** ✅ *(completada)*

- Devuelve `Fizz` si el número es divisible por 3.
- Devuelve `Buzz` si el número es divisible por 5.
- Devuelve `FizzBuzz` si el número es divisible por 3 y por 5.
- Devuelve el mismo número (como texto) si no se cumple nada de lo anterior.

**Etapa 2** ✅ *(completada)*

- Devuelve `Fizz` si el número es divisible por 3 **o si contiene un 3** (ej.: 534 → Fizz).
- Devuelve `Buzz` si el número es divisible por 5 **o si contiene un 5** (ej.: 25 → Buzz).

## Stack

| Herramienta | Uso |
|---|---|
| Java 21 | Lenguaje |
| Maven | Build y gestión de dependencias |
| JUnit 5 | Tests |
| JaCoCo | Informe de cobertura |

## Cómo ejecutar los tests

```bash
mvn test
```

La salida muestra cada test con su nombre (reporter en árbol de surefire):

![Tests en la terminal](docs/tests-terminal.png)

## Cobertura

El mismo `mvn test` genera el informe de JaCoCo en `target/site/jacoco/index.html`:

![Cobertura total](docs/coverage-total.png)

`FizzBuzz` (toda la lógica) está al **100 %** de instrucciones y ramas. `App` queda al 88 % porque JaCoCo cuenta su constructor implícito, que nunca se instancia — el `main` sí está cubierto por un test humo.

## Diagrama de clase

```mermaid
classDiagram
    class FizzBuzz {
        +convert(int numero) String
        +generateSequence(int hasta) List~String~
    }
    class App {
        +main(String[] args)$ void
    }
    App ..> FizzBuzz : usa
```

`FizzBuzz` concentra toda la lógica: `convert` transforma un número y `generateSequence` genera la secuencia completa. `App` solo es el punto de entrada — pide la lista y la imprime.

## Los tests

| Test | Regla que protege |
|---|---|
| `devuelve_el_numero_1_como_texto_si_no_es_divisible` | Número no divisible → texto del número |
| `devuelve_el_2_como_texto_si_no_es_divisible` | Generaliza el caso anterior |
| `devuelve_el_3_como_Fizz` | Divisible por 3 → `Fizz` |
| `devuelve_el_5_como_Buzz` | Divisible por 5 → `Buzz` |
| `devuelve_el_15_como_FizzBuzz` | Divisible por 3 y 5 → `FizzBuzz` |
| `devuelve_el_13_como_Fizz` | Contiene un 3 → `Fizz` (Etapa 2) |
| `devuelve_el_52_como_Buzz` | Contiene un 5 → `Buzz` (Etapa 2) |
| `genera_la_secuencia_del_1_al_100` | `generateSequence(100)` devuelve las 100 conversiones en orden |
| `el_main_se_ejecuta_sin_errores` | Test humo: el programa completo arranca e imprime sin fallar |
