# java-ex-iulian

Ejercicios de Java del bootcamp fullstack (Factoría F5). Cada ejercicio vive en su propia carpeta, como proyecto Maven independiente con su README, sus tests y su informe de coverage.

## Ejercicios

| Carpeta | Ejercicio | Temas |
|---------|-----------|-------|
| [`fizzbuzz/`](fizzbuzz/) | Kata FizzBuzz | TDD, JUnit 5, JaCoCo |
| [`persona/`](persona/) | Modelado de la clase Persona | POO, encapsulación, tests unitarios |
| [`multiplication-table/`](multiplication-table/) | Tabla de multiplicar | Bucles, colecciones, tests parametrizados, inyección de dependencias |

## Cómo ejecutar los tests de un ejercicio

```bash
cd <carpeta-del-ejercicio>
mvn test
```

El informe de coverage de JaCoCo se genera en `target/site/jacoco/index.html`.
