package PracticingThread.Java001MultiThreading;
// multi threading using Thread

// Thread is a Class that impliments Runnable
// Step 1: extends Thread
// Step 2: Over ride run(from Thread) to wetw your custom code for Multi threading
// Step 3: Create an object, call start() method ,NOT run(); run is a scam...
//         basic java bro..it would be a method call only.
// This much is basics bout Multithreading using Thread class

public class MultiThreading1 extends Thread {

    @Override
    public void run()  {
        int counter = 0;
        while (true) {
            try {
                System.out.println("Counter thread: "+counter+", name is "+ Thread.currentThread().getName());
                if (counter > 9 ) {
                    counter = 0;
                }else {
                    counter++;
                }
                Thread.sleep(1000);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Counter Thread was interrupted, stopping task.");
                break; 
            }
        }

    }

    public static void main(String[] args) {
        System.out.println("Main Thread "+ Thread.currentThread().getName());
        MultiThreading1 m1 = new MultiThreading1();
        m1.start();
        new Thread(() -> {
            while (true) {
                try{
                    Thread.sleep(800);
                    System.out.println("Instant Thread"+ Thread.currentThread().getName());
                }
                catch(InterruptedException e){
                    Thread.currentThread().interrupt();
                    System.out.println("Instant Thread was interrupted, stopping task.");
                    break; 
                }
            }
        }).start();
        //if u use run here...
        //thread will be main thread, not multithread operation
        // it will call Thread class's run not over riden run
        
    }

}
