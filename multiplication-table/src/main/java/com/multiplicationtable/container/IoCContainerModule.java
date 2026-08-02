package com.multiplicationtable.container;

import com.google.inject.AbstractModule;
import com.multiplicationtable.InterfaceMultiplicationTable;
import com.multiplicationtable.MultiplicationTable;
import com.multiplicationtable.MultiplicationTableFormatter;

public class IoCContainerModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(InterfaceMultiplicationTable.class).to(MultiplicationTable.class).asEagerSingleton();
        bind(MultiplicationTableFormatter.class).asEagerSingleton();
    }

}
