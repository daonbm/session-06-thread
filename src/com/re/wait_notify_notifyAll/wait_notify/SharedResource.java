package com.re.wait_notify_notifyAll.wait_notify;

class SharedResource {
    private int data;
    private boolean hasData = false;

    public synchronized void produce(int value) {
        try {
            while (hasData) {
                wait(); // chờ consumer lấy dữ liệu
            }

            data = value;
            System.out.println("Producer tạo: " + data);

            hasData = true;

            notify(); // báo consumer
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public synchronized void consume() {
        try {
            while (!hasData) {
                wait(); // chờ producer tạo dữ liệu
            }

            System.out.println("Consumer lấy: " + data);

            hasData = false;

            notify(); // báo producer tiếp tục
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
