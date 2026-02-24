package Inheritance.Multiple;

import java.util.*;

interface Writer {
    void write(String w);
}

interface Reader {
    void read(String r);
}

class Device implements Writer, Reader {
    public void write(String w) {
        System.out.println(w);
    }

    public void read(String r) {
        System.out.println(r);
    }
}

public class MultipleDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String w = sc.nextLine();
        String r = sc.nextLine();

        Device d = new Device();
        d.write(w);
        d.read(r);
    }
}