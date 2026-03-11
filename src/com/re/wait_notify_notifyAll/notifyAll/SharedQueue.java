package com.re.wait_notify_notifyAll.notifyAll;

public class SharedQueue {

    private boolean available = false;

    public synchronized void produce() {

        System.out.println("Producer tạo dữ liệu");

        available = true;

        notifyAll(); // đánh thức tất cả thread đang chờ
    }

    public synchronized void consume(String name) {

        try {
            while (!available) {
                System.out.println(name + " đang chờ...");
                wait();
            }

            System.out.println(name + " nhận được dữ liệu");

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
