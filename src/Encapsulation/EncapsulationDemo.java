package Encapsulation;

import java.util.*;

class Account {
    private String holder;
    private double balance;

    public void setHolder(String holder) {
        this.holder = holder;
    }

    public String getHolder() {
        return holder;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }
}

public class EncapsulationDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account acc = new Account();

        String name = sc.nextLine();
        double bal = sc.nextDouble();

        acc.setHolder(name);
        acc.setBalance(bal);

        System.out.println(acc.getHolder() + " " + acc.getBalance());
    }
}