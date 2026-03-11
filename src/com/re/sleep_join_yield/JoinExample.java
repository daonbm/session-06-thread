package com.re.sleep_join_yield;

public class JoinExample {
    public static void main(String[] args) throws InterruptedException {

        Thread worker = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Worker: " + i);
                try {
                    Thread.sleep(500);
                } catch (Exception e) {
                }
            }
        });

        worker.start();

        worker.join(); // main chờ worker chạy xong

        System.out.println("Main thread tiếp tục chạy");
    }
}
