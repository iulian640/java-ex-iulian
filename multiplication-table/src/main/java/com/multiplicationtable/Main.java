package com.multiplicationtable;

public class Main {

    private static final int DEMO_NUMBER = 3;

    public static void main(String[] args) {
        MultiplicationTablePrinter printer = new MultiplicationTablePrinter(new MultiplicationTable());
        printer.print(DEMO_NUMBER);
    }
}
