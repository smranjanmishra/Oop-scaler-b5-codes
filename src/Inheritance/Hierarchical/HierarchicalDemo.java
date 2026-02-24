package Inheritance.Hierarchical;

import java.util.*;

class Shape {
    void info() {
        System.out.println("Shape");
    }
}

class Circle extends Shape {
    void radius(int r) {
        System.out.println(r);
    }
}

class Square extends Shape {
    void side(int s) {
        System.out.println(s);
    }
}

public class HierarchicalDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
        int s = sc.nextInt();

        Circle c = new Circle();
        Square sq = new Square();

        c.info();
        c.radius(r);

        sq.info();
        sq.side(s);
    }
}