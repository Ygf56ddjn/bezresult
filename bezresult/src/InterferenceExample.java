package ru.demo.interference1;


class InterferenceExample {
    private static final int HUNDRED_MILLION = 100_000_000;

    boolean shouldStop(int currentValue) {
        return currentValue >= HUNDRED_MILLION;
    }

    void example() throws InterruptedException {
        ru.demo.interference1.InterferenceThread thread1 = new ru.demo.interference1.InterferenceThread(this);
        ru.demo.interference1.InterferenceThread thread2 = new ru.demo.interference1.InterferenceThread(this);
        thread1.start();
        thread2.start();
        thread1.join();
        thread2.join();
        System.out.println("Expected: " + HUNDRED_MILLION);
        System.out.println("Result: " + thread1.getI());
    }
}