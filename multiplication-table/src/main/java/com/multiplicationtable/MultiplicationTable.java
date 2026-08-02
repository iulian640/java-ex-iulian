package com.multiplicationtable;

public class MultiplicationTable {

    public String buildRow(int number, int multiplier) {

        return String.format("%d x %d = %d", number, multiplier, number * multiplier);
    }

}
