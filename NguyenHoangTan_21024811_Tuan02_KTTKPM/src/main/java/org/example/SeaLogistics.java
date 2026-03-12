package org.example;

class SeaLogistics extends Logistics {
    public Transport createTransport() {
        return new Ship();
    }
}