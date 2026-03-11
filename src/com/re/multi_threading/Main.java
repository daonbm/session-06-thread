package com.re.multi_threading;


public class Main {

    public static void main(String[] args) {
        Car playerA = new Car("A");
        Car playerB = new Car("B");
        Car playerC = new Car("C");

        Thread thread1 = new Thread(playerA);
        Thread thread2 = new Thread(playerB);
        Thread thread3 = new Thread(playerC);

        System.out.println("Distance: 100KM");
        thread1.start();
        thread2.start();
        thread3.start();
    }
}
