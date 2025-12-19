package ru.demo.interference1;


public class InterferenceThread extends Thread {
    private final ru.demo.interference1.InterferenceExample checker;
    private static int i;
    private static final Object lock = new Object();

    InterferenceThread(ru.demo.interference1.InterferenceExample checker) {
        this.checker = checker;
    }

    int getI() {
        return i;
    }

    public void run() {
        while (true) {
            synchronized (lock) {
                if (checker.shouldStop(i)) {
                    break;
                }
                i++;
            }
        }
    }
}