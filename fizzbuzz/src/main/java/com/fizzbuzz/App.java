package com.fizzbuzz;

import java.util.List;

public class App {

    public static void main(String[] args) {

    FizzBuzz fizzBuzz = new FizzBuzz();

    List<String> lista = fizzBuzz.generateSequence(100);

    for (String linea : lista) {
        System.out.println(linea);
    }
}

}
