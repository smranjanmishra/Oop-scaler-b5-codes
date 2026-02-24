package Abstraction;

import java.util.*;

abstract class Payment {
    abstract void pay(int amount);
}

class UPI extends Payment {
    void pay(int amount) {
        System.out.println(amount);
    }
}

public class AbstractClassDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int amt = sc.nextInt();

        Payment p = new UPI();
        p.pay(amt);
    }
}