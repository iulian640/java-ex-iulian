package com.multiplicationtable;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MultiplicationTableFormatterTest {

    private MultiplicationTableFormatter formatter;

    @BeforeEach
    void setUp() {
        formatter = new MultiplicationTableFormatter(new FakeMultiplicationTable());
    }

    @Test
    void testFormat_TableOfOne_ShouldReturnEveryRow() {
        String result = formatter.format(1);

        assertThat(result, containsString("1 x 1 = 1"));
        assertThat(result, containsString("1 x 2 = 2"));
    }

    private static class FakeMultiplicationTable implements InterfaceMultiplicationTable {

        @Override
        public String buildRow(int number, int multiplier) {
            return "fake row";
        }

        @Override
        public List<String> buildTable(int number) {
            return List.of("1 x 1 = 1", "1 x 2 = 2");
        }
    }
}
