# Exercise: multiplication table

Console program that prints the multiplication table of a number, from 1 to 10. Built with TDD (JUnit 5 + Hamcrest), coverage measured with JaCoCo and dependencies wired with Guice.

## Brief

One method builds a single row out of two numbers; a loop repeats it to build the whole table. Results are stored in a collection instead of an array.

## Class diagram

```mermaid
classDiagram
    class InterfaceMultiplicationTable {
        <<interface>>
        +buildRow(number, multiplier) String
        +buildTable(number) List~String~
    }

    class MultiplicationTable {
        -int FIRST_MULTIPLIER
        -int LAST_MULTIPLIER
        +buildRow(number, multiplier) String
        +buildTable(number) List~String~
    }

    class MultiplicationTableFormatter {
        -InterfaceMultiplicationTable multiplicationTable
        +MultiplicationTableFormatter(multiplicationTable)
        +format(number) String
    }

    class Main {
        -int DEMO_NUMBER
        +main(args)
    }

    InterfaceMultiplicationTable <|.. MultiplicationTable
    MultiplicationTableFormatter --> InterfaceMultiplicationTable
    Main --> MultiplicationTableFormatter
```

## Design decisions

- **`ArrayList` as the collection**: the table is written once and read whole when printing, so fast index access is what matters. The variable is declared as `List` to depend on the interface rather than the implementation.
- **Methods return, only `Main` prints**: `buildRow` and `format` return text instead of writing to the screen. That makes them verifiable by comparing the returned value, and keeps console output in a single place.
- **`StringBuilder` inside the formatter loop**: concatenating with `+` in a loop creates a new `String` object on every pass.
- **Constants instead of literals**: `FIRST_MULTIPLIER` and `LAST_MULTIPLIER` describe the bounds of the table; `DEMO_NUMBER` is the sample number `Main` prints.
- **Dependency injection**: `MultiplicationTableFormatter` takes the `InterfaceMultiplicationTable` contract through its constructor. Its test passes a test double with fixed rows, so the formatter is verified in isolation from the calculation.
- **IoC container (Guice)**: `IoCContainerModule` declares which implementation resolves the contract, and `Main` asks the injector for the instance instead of building the chain by hand.

### A note on the last two

Splitting the calculation from the formatting pays for itself here: it removes the side effect and makes the output testable. The contract and the container do not. With a single implementation and three classes, injecting `InterfaceMultiplicationTable` and resolving it through Guice buys nothing the constructor was not already doing, and the container needs a test of its own to stay above the coverage threshold. They are in place to practise the pattern, not because the problem asks for it. The point where they would start earning their keep is a second implementation to swap in.

## Running it

```bash
mvn compile exec:java -Dexec.mainClass=com.multiplicationtable.Main
```

Output:

```
3 x 1 = 3
3 x 2 = 6
...
3 x 10 = 30
```

## Running the tests

```bash
mvn test
```

The JaCoCo coverage report is written to `target/site/jacoco/index.html`.

## Tests and coverage

Seven tests, all written before the implementation:

- `buildRow` is covered by a parameterized test (`@ParameterizedTest` + `@MethodSource`) with three cases, including multiplier 0 and 10.
- `buildTable` checks that it returns ten rows.
- `format` uses a test double implementing the contract and returning fixed rows, so the test does not depend on the calculation.
- `IoCContainerModule` is checked twice: that the contract resolves to `MultiplicationTable`, and that the formatter comes out of the injector with its dependency already in place.

All seven tests passing:

![Tests passing](docs/tests-verdes.png)

Coverage at 80% (70% required). What is left uncovered is `Main`, which only wires objects together and prints:

![Coverage](docs/coverage.png)
