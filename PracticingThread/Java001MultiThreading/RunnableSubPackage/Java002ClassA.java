package PracticingThread.Java001MultiThreading.RunnableSubPackage;

public class Java002ClassA implements Runnable {
    @Override
    public void run() {
        System.out.println("Multi thread" + Thread.currentThread().getName());
    }

}
