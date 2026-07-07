package com.fizzbuzz;

import java.util.ArrayList;
import java.util.List;
import java.util.ArrayList;
public class FizzBuzz {

    public String convert(int numero) {

        if (numero % 5 == 0 && numero % 3 == 0) {
            return "FizzBuzz";
        }

        else if (numero % 3 == 0 || String.valueOf(numero).contains("3")) {
            return "Fizz";
        }

        else if (numero % 5 == 0 || String.valueOf(numero).contains("5")) {
            return "Buzz";
        }

        return String.valueOf(numero);
    }

    public List<String> generateSequence(int hasta){
        List<String> lista = new ArrayList<>();

        for (int i = 1; i<= hasta; i++){
            lista.add(convert(i));
        }

        return lista;
    }
}
