# java-ex-iulian

Java exercises from the Factoría F5 fullstack training. Each exercise lives in its own folder as an independent Maven project, with its own README, tests and coverage report.

## Exercises

| Folder | Exercise | Topics |
|--------|----------|--------|
| [`fizzbuzz/`](fizzbuzz/) | FizzBuzz kata | TDD, JUnit 5, JaCoCo |
| [`persona/`](persona/) | Persona class modeling | OOP, encapsulation, unit tests |
| [`multiplication-table/`](multiplication-table/) | Multiplication table | Loops, collections, parameterized tests, dependency injection |
| [`bank-account/`](bank-account/) | Bank account hierarchy | Inheritance, polymorphism, Liskov, protected fields, JaCoCo |

## How to run the tests of an exercise

```bash
cd <exercise-folder>
mvn test
```

The JaCoCo coverage report is generated at `target/site/jacoco/index.html`.
