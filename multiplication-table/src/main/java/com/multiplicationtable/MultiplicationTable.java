package com.multiplicationtable;

import java.util.List;
import java.util.ArrayList;

public class MultiplicationTable implements InterfaceMultiplicationTable {

    private final int FIRST_MULTIPLIER = 1;
    private final int LAST_MULTIPLIER = 10;

    public String buildRow(int number, int multiplier) {

        return String.format("%d x %d = %d", number, multiplier, number * multiplier);
    }

    public List<String> buildTable(int number) {

        List<String> table = new ArrayList<>();

        for (int multiplier = FIRST_MULTIPLIER; multiplier <= LAST_MULTIPLIER; multiplier++) {

            table.add(buildRow(number, multiplier));
        }
        return table;
    }

}
