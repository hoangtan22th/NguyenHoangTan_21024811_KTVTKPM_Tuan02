package org.example;
abstract class Logistics {
    // factory method
    abstract Transport createTransport();

    public void planDelivery() {
        Transport t = createTransport();
        t.deliver();
    }

}