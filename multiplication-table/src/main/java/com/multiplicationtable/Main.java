package com.multiplicationtable;

import com.google.inject.Guice;
import com.google.inject.Injector;
import com.multiplicationtable.container.IoCContainerModule;

public class Main {

    private static final int DEMO_NUMBER = 3;

    public static void main(String[] args) {
        Injector injector = Guice.createInjector(new IoCContainerModule());
        MultiplicationTableFormatter formatter = injector.getInstance(MultiplicationTableFormatter.class);
        System.out.print(formatter.format(DEMO_NUMBER));
    }
}
