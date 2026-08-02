package com.multiplicationtable;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;
import java.util.List;
import java.util.stream.Stream;

public class MultiplicationTableTest {

    private MultiplicationTable multiplicationTable;

    @BeforeEach
    void setUp() {
        multiplicationTable = new MultiplicationTable();
    }

    @Test
    void testBuildTable_TableOfThree_ShouldReturnTenRows() {
        int expected = 10;

        List<String> result = multiplicationTable.buildTable(3);

        assertThat(result.size(), is(equalTo(expected)));
    }

    @ParameterizedTest(name = "{0} x {1} is expected to output {2}")
    @MethodSource("buildRowTestCases")
    void testBuildRow(int number, int multiplier, String expected) {
        assertThat(multiplicationTable.buildRow(number, multiplier), is(equalTo(expected)));
    }

    private static Stream<Arguments> buildRowTestCases() {
        return Stream.of(
                Arguments.of(3, 4, "3 x 4 = 12"),
                Arguments.of(3, 0, "3 x 0 = 0"),
                Arguments.of(3, 10, "3 x 10 = 30"));
    }
}
