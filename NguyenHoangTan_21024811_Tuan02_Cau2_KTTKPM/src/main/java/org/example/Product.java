package org.example;

public abstract class Product {
    interface Chair {
        void sitOn();
        boolean hasLegs();
    }

    interface Sofa {
        void lieOn();
        boolean isComfortable();
    }

    interface CoffeeTable {
        void putCoffee();
        String getSize();
    }
}
