package com.multiplicationtable;

import java.util.List;

public class MultiplicationTablePrinter {

    private InterfaceMultiplicationTable multiplicationTable;

    public MultiplicationTablePrinter(InterfaceMultiplicationTable multiplicationTable) {
        this.multiplicationTable = multiplicationTable;
    }

    public void print(int number) {

        List<String> table = multiplicationTable.buildTable(number);

        for (String row : table) {
            System.out.println(row);
        }
    }
}
