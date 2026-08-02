package com.multiplicationtable;

import java.util.List;

public interface InterfaceMultiplicationTable {

    public String buildRow(int number, int multiplier);

    public List<String> buildTable(int number);
}
