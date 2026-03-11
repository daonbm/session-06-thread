package com.re.creating;

public class CountdownByIRunnable implements Runnable {
    private int start;

    public CountdownByIRunnable(int start) {
        this.start = start;
    }

    @Override
    public void run() {
        for (int i = start; i > 0; i--) {
            System.out.println(Thread.currentThread().getName() + ": " + i);
            try {
                Thread.sleep(1000); // Tạm dừng 1 giây
            } catch (InterruptedException e) {
                System.out.println("Countdown interrupted!");
                break;
            }
        }
        System.out.println("Happy new year!");
    }

    public static void main(String[] args) {
        int countdownFrom = 10;
        CountdownByIRunnable countdown = new CountdownByIRunnable(countdownFrom);
        Thread thread = new Thread(countdown, "Countdown");
        thread.start();
    }
}

