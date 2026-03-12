package org.example;
import org.example.Product.*;
public class ModernFamily {
    // Modern Family
    class ModernChair implements Chair {
        public void sitOn() { System.out.println("Ngồi trên ghế Modern."); }
        public boolean hasLegs() { return true; }
    }

    class ModernSofa implements Sofa {
        public void lieOn() { System.out.println("Nằm trên sofa Modern."); }
        public boolean isComfortable() { return true; }
    }

    class ModernCoffeeTable implements CoffeeTable {
        public void putCoffee() { System.out.println("Đặt cốc trên bàn Modern."); }
        public String getSize() { return "Medium"; }
    }

    // Victorian Family
    class VictorianChair implements Chair {
        public void sitOn() { System.out.println("Ngồi trên ghế Victorian."); }
        public boolean hasLegs() { return true; }
    }

    class VictorianSofa implements Sofa {
        public void lieOn() { System.out.println("Nằm trên sofa Victorian."); }
        public boolean isComfortable() { return true; }
    }

    class VictorianCoffeeTable implements CoffeeTable {
        public void putCoffee() { System.out.println("Đặt cốc trên bàn Victorian."); }
        public String getSize() { return "Large"; }
    }
}
