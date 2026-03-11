package com.re.sleep_join_yield;

public class YieldExample {

    static class MyThread extends Thread {

        public MyThread(String name) {
            super(name);
        }

        public void run() {
            for (int i = 1; i <= 5; i++) {
                System.out.println(getName() + " : " + i);

                if (i == 2) {
                    Thread.yield(); // nhường CPU
                }
            }
        }
    }

    public static void main(String[] args) {

        MyThread t1 = new MyThread("Thread-A");
        MyThread t2 = new MyThread("Thread-B");

        t1.start();
        t2.start();
    }
}
