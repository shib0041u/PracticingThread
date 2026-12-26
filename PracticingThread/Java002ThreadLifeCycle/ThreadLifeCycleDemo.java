package PracticingThread.Java002ThreadLifeCycle;

public class ThreadLifeCycleDemo {
    private static final Object LOCK = new Object();

    public static void main(String[] args) throws InterruptedException {

        // 1. Thread holding LOCK briefly so our worker thread hits BLOCKED
        Thread blocker = new Thread(() -> {
            synchronized (LOCK) {
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        // 2. Worker thread we will observe through all states
        Thread worker = new Thread(() -> {
            try {
                // Triggers TIMED_WAITING
                Thread.sleep(200);

                // Triggers BLOCKED (blocker is still holding LOCK)
                synchronized (LOCK) {
                    // Triggers WAITING (indefinite wait until notified)
                    LOCK.wait();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // State: NEW
        System.out.println("1. Before start():          " + worker.getState());

        blocker.start();    //abhi blocker start ho gaya 500ms ka sleep h
        worker.start();     // toh worker wala thread new pe hi h

        // State: RUNNABLE
        System.out.println("2. Right after start():     " + worker.getState());

        // Give worker time to enter Thread.sleep(200) -> TIMED_WAITING
        Thread.sleep(50);
        System.out.println("3. Inside sleep(200):       " + worker.getState());

        // Give worker time to wake up and try acquiring LOCK -> BLOCKED
        Thread.sleep(250);
        System.out.println("4. Waiting for LOCK:        " + worker.getState());

        // Give blocker time to release LOCK so worker calls LOCK.wait() -> WAITING
        Thread.sleep(300);
        System.out.println("5. Inside LOCK.wait():      " + worker.getState());

        // Wake up the worker thread
        synchronized (LOCK) {
            LOCK.notify();
        }

        // Wait for worker to finish completely
        worker.join();

        // State: TERMINATED
        System.out.println("6. After worker finishes:   " + worker.getState());
    }
}

