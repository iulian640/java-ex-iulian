package com.multiplicationtable;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;
import java.util.List;

public class MultiplicationTableTest {

    private MultiplicationTable multiplicationTable;

    @BeforeEach
    void setUp() {
        multiplicationTable = new MultiplicationTable();
    }

    @Test
    void testBuildRow_ThreeTimesFour_ShouldReturnFormattedRow() {
        String expected = "3 x 4 = 12";

        String result = multiplicationTable.buildRow(3, 4);

        assertThat(result, is(equalTo(expected)));
    }

    @Test
    void testBuildTable_TableOfThree_ShouldReturnTenRows() {
        int expected = 10;

        List<String> result = multiplicationTable.buildTable(3);

        assertThat(result.size(), is(equalTo(expected)));
    }

}
