package Polymorphism;

import java.util.*;

class Bird {
    void sound() {
        System.out.println("Bird sound");
    }
}

class Sparrow extends Bird {
    void sound() {
        System.out.println("Chirp");
    }
}

public class OverridingDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();

        Bird b;
        if (choice == 1) {
            b = new Bird();
        } else {
            b = new Sparrow();
        }

        b.sound();
    }
}