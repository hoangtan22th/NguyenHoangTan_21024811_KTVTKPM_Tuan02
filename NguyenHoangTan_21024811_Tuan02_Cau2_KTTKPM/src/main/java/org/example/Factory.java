package org.example;
import org.example.Product.*;

public abstract class Factory {
    interface FurnitureFactory {
        Chair createChair();
        Sofa createSofa();
        CoffeeTable createCoffeeTable();
    }
}
