package Inheritance.SingleLevel;

import java.util.*;

class Vehicle {
    void type() {
        System.out.println("Vehicle");
    }
}

class Bike extends Vehicle {
    void brand(String b) {
        System.out.println(b);
    }
}

public class SingleLevelDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String brand = sc.nextLine();

        Bike obj = new Bike();
        obj.type();
        obj.brand(brand);
    }
}