package Inheritance.Multilevel;

import java.util.*;

class Fruit {
    void category() {
        System.out.println("Fruit");
    }
}

class Mango extends Fruit {
    void color(String c) {
        System.out.println(c);
    }
}

class Alphonso extends Mango {
    void taste(String t) {
        System.out.println(t);
    }
}

public class MultilevelDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String color = sc.nextLine();
        String taste = sc.nextLine();

        Alphonso obj = new Alphonso();
        obj.category();
        obj.color(color);
        obj.taste(taste);
    }
}