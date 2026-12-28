package ru.aston.hometask.module4;

public class AlternatingThreads {

    private static final Object lock = new Object();

    private static boolean firstTurn = true;

    public static void main(String[] args) {

        Thread thread1 = new Thread(() -> {
            while (true) {
                synchronized (lock) {

                    while (!firstTurn) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }

                    System.out.println("1");

                    firstTurn = false;

                    lock.notifyAll();
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            while (true) {
                synchronized (lock) {

                    while (firstTurn) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }

                    System.out.println("2");

                    firstTurn = true;

                    lock.notifyAll();
                }
            }
        });

        thread1.start();
        thread2.start();
    }

}
