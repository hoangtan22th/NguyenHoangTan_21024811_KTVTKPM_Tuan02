package org.example;

class RoadLogistics extends Logistics {
    public Transport createTransport() {
        return new Truck();
    }
}