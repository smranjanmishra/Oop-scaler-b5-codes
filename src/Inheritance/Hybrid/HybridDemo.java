package Inheritance.Hybrid;

import java.util.*;

interface Playable {
    void play(String g);
}

class Console {
    void power() {
        System.out.println("On");
    }
}

class GamingConsole extends Console implements Playable {
    public void play(String g) {
        System.out.println(g);
    }
}

public class HybridDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String game = sc.nextLine();

        GamingConsole obj = new GamingConsole();
        obj.power();
        obj.play(game);
    }
}