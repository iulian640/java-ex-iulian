package com.multiplicationtable;

import java.util.List;

import com.google.inject.Inject;

public class MultiplicationTableFormatter {

    private InterfaceMultiplicationTable multiplicationTable;

    @Inject
    public MultiplicationTableFormatter(InterfaceMultiplicationTable multiplicationTable) {
        this.multiplicationTable = multiplicationTable;
    }

    public String format(int number) {

        List<String> table = multiplicationTable.buildTable(number);

        StringBuilder text = new StringBuilder();

        for (String row : table) {
            text.append(row).append(System.lineSeparator());
        }

        return text.toString();
    }
}
