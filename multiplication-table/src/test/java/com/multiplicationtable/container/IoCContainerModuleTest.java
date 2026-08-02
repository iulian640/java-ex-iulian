package com.multiplicationtable.container;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.instanceOf;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.google.inject.Guice;
import com.google.inject.Injector;
import com.multiplicationtable.InterfaceMultiplicationTable;
import com.multiplicationtable.MultiplicationTable;
import com.multiplicationtable.MultiplicationTableFormatter;

public class IoCContainerModuleTest {

    private Injector injector;

    @BeforeEach
    void setUp() {
        injector = Guice.createInjector(new IoCContainerModule());
    }

    @Test
    void testConfigure_InterfaceMultiplicationTable_ShouldResolveToMultiplicationTable() {
        InterfaceMultiplicationTable resolved = injector.getInstance(InterfaceMultiplicationTable.class);

        assertThat(resolved, is(instanceOf(MultiplicationTable.class)));
    }

    @Test
    void testConfigure_Formatter_ShouldBeInjectedAndUsable() {
        MultiplicationTableFormatter formatter = injector.getInstance(MultiplicationTableFormatter.class);

        assertThat(formatter, is(notNullValue()));
        assertThat(formatter.format(3), is(notNullValue()));
    }
}
