package Abstraction;

import java.util.*;

interface Remote {
    void press(int b);
}

class TVRemote implements Remote {
    public void press(int b) {
        System.out.println(b);
    }
}

public class InterfaceDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int btn = sc.nextInt();

        Remote r = new TVRemote();
        r.press(btn);
    }
}