package Polymorphism;

import java.util.*;

class Calculator {
    int multiply(int a, int b) {
        return a * b;
    }

    int multiply(int a, int b, int c) {
        return a * b * c;
    }
}

public class OverloadingDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();
        int z = sc.nextInt();

        Calculator cal = new Calculator();
        System.out.println(cal.multiply(x, y));
        System.out.println(cal.multiply(x, y, z));
    }
}