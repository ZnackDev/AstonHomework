package ru.aston.hometask.module4;

public class LiveLock {

    static class Worker {
        private boolean active = true;

        public boolean isActive() {
            return active;
        }

        public void work(Worker other) {
            while (active) {
                if (other.isActive()) {
                    System.out.println(
                            Thread.currentThread().getName()
                                    + ": уступаю другому потоку"
                    );

                    Thread.yield();
                    continue;
                }

                System.out.println(
                        Thread.currentThread().getName()
                                + ": выполняю работу"
                );

                active = false;
            }
        }
    }

    public static void main(String[] args) {

        Worker worker1 = new Worker();
        Worker worker2 = new Worker();

        Thread thread1 = new Thread(
                () -> worker1.work(worker2), "Поток 1"
        );

        Thread thread2 = new Thread(
                () -> worker2.work(worker1), "Поток 2"
        );

        thread1.start();
        thread2.start();
    }

}
