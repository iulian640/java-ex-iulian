# Bank Account — Cuenta Bancaria

## Descripción

Modelo de cuentas bancarias en Java que ejercita herencia y polimorfismo. Una clase base
`Cuenta` define el comportamiento común —consignar, retirar, calcular el interés mensual y
generar el extracto— y dos clases hijas lo redefinen con sus propias reglas:

- **Cuenta de ahorros**: se desactiva si el saldo baja de 10.000, y entonces deja de admitir
  movimientos. A partir del quinto retiro del mes cobra 1.000 de comisión por cada retiro
  adicional.
- **Cuenta corriente**: permite retirar más dinero del que hay; lo que falta queda registrado
  como sobregiro, y las consignaciones posteriores lo van cancelando antes de sumar al saldo.

Los atributos de `Cuenta` son `protected`, de modo que las hijas los usan directamente pero
quedan cerrados al exterior, que solo accede a través de los métodos públicos.

## Pre-requisitos

| Herramienta | Versión |
|---|---|
| Java JDK | 21 |
| Maven | 3.6.3 o superior |

JUnit 5, Mockito y JaCoCo los descarga Maven solo.

## Instalación

```bash
git clone https://gitlab.com/iulian27/java-ex-iulian.git
cd java-ex-iulian/bank-account
mvn clean compile
```

## Ejecución

`App` contiene una demostración: crea una cuenta de ahorros y una corriente, opera con ellas y
recorre las dos con el mismo bucle para imprimir sus extractos.

```bash
mvn exec:java
```

```
CuentaAhorros
Saldo: 13567,50
Comisión mensual: 1000,00
Transacciones: 6

CuentaCorriente
Saldo: 0,00
Comisión mensual: 0,00
Transacciones: 2
Sobregiro: 200,00
```

## Diagrama UML de clases

![Diagrama de clases](docs/img/diagrama-clases.png)

```mermaid
classDiagram
    direction TB

    class Cuenta {
        #float saldo
        #int numeroConsignaciones
        #int numeroRetiros
        #float tasaAnual
        #float comisionMensual
        +Cuenta(float saldo, float tasaAnual)
        +consignar(float cantidad) boolean
        +retirar(float cantidad) boolean
        +calcularInteresMensual() void
        +extractoMensual() void
        +imprimir() String
        +getNumeroTransacciones() int
    }

    class CuentaAhorros {
        -boolean activa
        +consignar(float cantidad) boolean
        +retirar(float cantidad) boolean
        +extractoMensual() void
        +imprimir() String
        +estaActiva() boolean
        -actualizarEstado() void
    }

    class CuentaCorriente {
        -float sobregiro
        +consignar(float cantidad) boolean
        +retirar(float cantidad) boolean
        +extractoMensual() void
        +imprimir() String
        +getSobregiro() float
    }

    Cuenta <|-- CuentaAhorros
    Cuenta <|-- CuentaCorriente
```

## Reglas de negocio

| Operación | Cuenta | Cuenta de ahorros | Cuenta corriente |
|---|---|---|---|
| Consignar | Suma al saldo y cuenta la operación | Solo si la cuenta está activa | Si hay sobregiro, primero lo cancela |
| Retirar | No permite superar el saldo | Solo si la cuenta está activa | Permite superar el saldo y genera sobregiro |
| Interés mensual | `saldo * (tasaAnual / 12 / 100)` | Heredado | Heredado |
| Extracto mensual | Resta la comisión y aplica el interés | Añade 1.000 por retiro a partir del quinto y recalcula si sigue activa | Invoca al método heredado |
| Imprimir | Todos los atributos | Saldo, comisión y transacciones | Saldo, comisión, transacciones y sobregiro |

Los métodos `consignar` y `retirar` devuelven `boolean` en lugar de lanzar excepciones: una
operación rechazada no es un error del programa, y así ninguna subclase incumple el contrato de
la clase padre (principio de sustitución de Liskov).

## Ejecución de los tests

```bash
mvn test
```

46 tests con JUnit 5, organizados en cuatro clases:

- `CuentaTest`: comportamiento de la clase base, incluidos los rechazos (retirar más del saldo,
  cantidades negativas o cero) y el cálculo del interés.
- `CuentaAhorrosTest`: activación e inactivación por saldo, bloqueo de movimientos con la cuenta
  inactiva y la comisión a partir del quinto retiro.
- `CuentaCorrienteTest`: generación de sobregiro, sobregiro acumulado y las tres formas de
  consignar sobre él (menos, justo y más).
- `HerenciaTest`: comprueba que las dos hijas se pueden usar allí donde se espera una `Cuenta`.

![Salida de mvn test](docs/img/tests-mvn.png)

### Cobertura

JaCoCo genera el informe en `target/site/jacoco/index.html` y la compilación falla si la
cobertura baja del 70%, el mínimo exigido. Cobertura actual: **99% de instrucciones y 100% de
ramas**, con las tres clases del modelo al 100%.

![Cobertura del proyecto](docs/img/cobertura-jacoco.png)

![Cobertura de las clases del modelo](docs/img/cobertura-clases.png)

Para abrir el informe completo:

```bash
mvn test
xdg-open target/site/jacoco/index.html
```

## Estructura del proyecto

```
src/main/java/com/bankaccount/
├── App.java                 demostración polimórfica
└── entities/
    ├── Cuenta.java          clase base
    ├── CuentaAhorros.java   hija: activa/inactiva y comisión por retiros
    └── CuentaCorriente.java hija: sobregiro
```

## Nota sobre los tipos

El enunciado pide que el saldo, la tasa y la comisión sean `float`, y así están implementados.
En una aplicación bancaria real se usaría `BigDecimal`, porque `float` arrastra errores de
redondeo en las operaciones con decimales. Por eso los tests comparan con un margen de
tolerancia (`DELTA = 0.01`) en lugar de exigir igualdad exacta.

## Autor

Iulian Timofei — [gitlab.com/iulian27](https://gitlab.com/iulian27)
