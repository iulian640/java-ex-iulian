# Bank Account

## Descripción

Modelo de cuentas bancarias en Java que ejercita herencia y polimorfismo. Una clase base
`Account` define el comportamiento común —consignar, retirar, calcular el interés mensual y
generar el extracto— y dos clases hijas lo redefinen con sus propias reglas:

- **Cuenta de ahorros**: se desactiva si el saldo baja de 10.000, y entonces deja de admitir
  movimientos. A partir del quinto retiro del mes cobra 1.000 de comisión por cada retiro
  adicional.
- **Cuenta corriente**: permite retirar más dinero del que hay; lo que falta queda registrado
  como sobregiro, y las consignaciones posteriores lo van cancelando antes de sumar al saldo.

Los atributos de `Account` son `protected`, de modo que las hijas los usan directamente pero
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
SavingsAccount
Balance: 13567,50
Monthly fee: 1000,00
Transactions: 6

CheckingAccount
Balance: 0,00
Monthly fee: 0,00
Transactions: 2
Overdraft: 200,00
```

## Diagrama UML de clases

![Diagrama de clases](docs/img/class-diagram.png)

```mermaid
classDiagram
    direction TB

    class Account {
        #float balance
        #int numberOfDeposits
        #int numberOfWithdrawals
        #float annualRate
        #float monthlyFee
        +Account(float balance, float annualRate)
        +deposit(float amount) boolean
        +withdraw(float amount) boolean
        +calculateMonthlyInterest() void
        +monthlyStatement() void
        +print() String
        +getBalance() float
        +getNumberOfDeposits() int
        +getNumberOfWithdrawals() int
        +getAnnualRate() float
        +getMonthlyFee() float
        +getNumberOfTransactions() int
    }

    class SavingsAccount {
        -boolean active
        +SavingsAccount(float balance, float annualRate)
        +deposit(float amount) boolean
        +withdraw(float amount) boolean
        +monthlyStatement() void
        +print() String
        +isActive() boolean
        -updateStatus() void
    }

    class CheckingAccount {
        -float overdraft
        +CheckingAccount(float balance, float annualRate)
        +deposit(float amount) boolean
        +withdraw(float amount) boolean
        +monthlyStatement() void
        +print() String
        +getOverdraft() float
    }

    Account <|-- SavingsAccount
    Account <|-- CheckingAccount
```

## Reglas de negocio

| Método | Account | SavingsAccount | CheckingAccount |
|---|---|---|---|
| deposit | Suma al saldo y cuenta la operación | Solo si la cuenta está activa | Si hay sobregiro, primero lo cancela |
| withdraw | No permite superar el saldo | Solo si la cuenta está activa | Permite superar el saldo y genera sobregiro |
| calculateMonthlyInterest | `balance * (annualRate / 12 / 100)` | Heredado | Heredado |
| monthlyStatement | Resta la comisión y aplica el interés | Añade 1.000 por retiro a partir del quinto y recalcula si sigue activa | Invoca al método heredado |
| print | Todos los atributos | Saldo, comisión y transacciones | Saldo, comisión, transacciones y sobregiro |

Los métodos `deposit` y `withdraw` devuelven `boolean` en lugar de lanzar excepciones: una
operación rechazada no es un error del programa, y así ninguna subclase incumple el contrato de
la clase padre (principio de sustitución de Liskov).

## Ejecución de los tests

```bash
mvn test
```

46 tests con JUnit 5, organizados en cuatro clases:

- `AccountTest`: comportamiento de la clase base, incluidos los rechazos (retirar más del saldo,
  cantidades negativas o cero) y el cálculo del interés.
- `SavingsAccountTest`: activación e inactivación por saldo, bloqueo de movimientos con la cuenta
  inactiva y la comisión a partir del quinto retiro.
- `CheckingAccountTest`: generación de sobregiro, sobregiro acumulado y las tres formas de
  consignar sobre él (menos, justo y más).
- `InheritanceTest`: comprueba que las dos hijas se pueden usar allí donde se espera una `Account`.

![Salida de mvn test](docs/img/test-run.png)

### Cobertura

JaCoCo genera el informe en `target/site/jacoco/index.html` y la compilación falla si la
cobertura baja del 70%, el mínimo exigido. Cobertura actual: **99% de instrucciones y 100% de
ramas**, con las tres clases del modelo al 100%.

![Cobertura del proyecto](docs/img/coverage-summary.png)

![Cobertura de las clases del modelo](docs/img/coverage-classes.png)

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
    ├── Account.java          clase base
    ├── SavingsAccount.java   hija: activa/inactiva y comisión por retiros
    └── CheckingAccount.java  hija: sobregiro
```

## Nota sobre los tipos

El enunciado pide que el saldo, la tasa y la comisión sean `float`, y así están implementados.
En una aplicación bancaria real se usaría `BigDecimal`, porque `float` arrastra errores de
redondeo en las operaciones con decimales. Por eso los tests comparan con un margen de
tolerancia (`DELTA = 0.01`) en lugar de exigir igualdad exacta.

## Autor

Iulian Timofei — [gitlab.com/iulian27](https://gitlab.com/iulian27)
