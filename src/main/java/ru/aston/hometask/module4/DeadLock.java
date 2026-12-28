package ru.aston.hometask.module4;

public class DeadLock {

    private static final Object lock1 = new Object();
    private static final Object lock2 = new Object();

    public static void main(String[] args) {

        Thread thread1 = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("Поток 1: захватил lock1");

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }

                System.out.println("Поток 1: ожидает lock2");

                synchronized (lock2) {
                    System.out.println("Поток 1: захватил lock2");
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            synchronized (lock2) {
                System.out.println("Поток 2: захватил lock2");

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }

                System.out.println("Поток 2: ожидает lock1");

                synchronized (lock1) {
                    System.out.println("Поток 2: захватил lock1");
                }
            }
        });

        thread1.start();
        thread2.start();
    }

}
