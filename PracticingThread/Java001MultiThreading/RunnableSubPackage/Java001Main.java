package PracticingThread.Java001MultiThreading.RunnableSubPackage;

public class Java001Main {
    public static void main(String[] args) {
        System.out.println("hello folks");

        // yeh h bilkul bakwas(i don't use slangs , bakwas is a synonym of bakchodi)
        // kya bakwas h bhai ek jagah pe implement karo
        // fir thread ka object ke andar do implement class ki object call karr ke
        // initialize karo
        // fir start karo ....gajab ka bakwas h ...we will use laaaambda
        Thread t1 = new Thread(new Java002ClassA());
        t1.start();

        Runnable runnn = () -> {
            System.out.println(" We are inside runnn");
            System.out.println("Thread is : " + Thread.currentThread().getName());
        };
        Thread t2 = new Thread(runnn);
        Thread t3 = new Thread(runnn, "Custom Name");
        t2.start();
        t3.start();

        // dekh liya ?? class banane ki jarurat ich hi nahi
        // but again i know lambda right?? if that task is not reusable??
        // for non-reusable shits

        // java 8 wala clean way
        new Thread(() -> {
            int count = 0;
            while (count < 10 && !Thread.currentThread().isInterrupted()) {
                try {
                    Thread.sleep(1000);
                    count++;
                    System.out.println("Instant Runnable: " + Thread.currentThread().getName());
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }).start();

        // Abb Java 11 , annonymus inner class...lamba h thoda syntax btw
        // point is not agar lamba syntax h toh kyun use karun
        // point should be, mujhe pata hona chahiye , how many ways are there
        // new Thread(runnable).start()---> starts the worker
        new Thread(new Runnable() {
            @Override
            public void run() {
                int count = 0;
                while (count < 10 && !Thread.currentThread().isInterrupted()) {
                    try {
                        Thread.sleep(1000);
                        count++;
                        System.out.println("Anonymous Runnable: " + Thread.currentThread().getName());
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            }
        }).start();
    }

}
