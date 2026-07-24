package threads;


import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/*
Challenge 1: The Newsletter Broadcaster (Easy)
Concepts: Runnable, ExecutorService (Thread Pools)
Real-World Scenario: A backend server needs to send a promotional email to 50 users. If you do this on the main thread, the server freezes until all 50 are sent.

The Task: 1. Create an ExecutorService with a fixed thread pool of exactly 5 workers.
2. Write a for loop that submits 50 distinct tasks to the manager.
3. Each task should be a Runnable (use a Lambda) that prints: "[Thread-Name] Sending email to User #X...", then sleeps for 500 milliseconds (to simulate network delay), and then prints "[Thread-Name] Email sent to User #X!".
4. Shut down the manager gracefully at the end.

Success Check: When you run it, you should see 5 emails being sent simultaneously, then a pause, then the next 5, until all 50 are done.
 */
public class Challenge1 {
    public static void main(String[] args) {
        ExecutorService pool = Executors.newFixedThreadPool(5);

        System.out.println("Start sending message on " + Thread.currentThread().getName());


        for (int i =1; i<=50; i++){
            int finalI = i;
            pool.execute(()->{
                System.out.println(Thread.currentThread().getName()+" -> Sending mail to user #User_"+ finalI);
                try {
                    Thread.sleep(1000);
                }
                catch (InterruptedException e){
                    System.out.println(e.getLocalizedMessage());
                }


            });


        }
        pool.shutdown();


        try{
           boolean finished = pool.awaitTermination(1, TimeUnit.MINUTES);
           if (finished) System.out.println("All mail sent");
           else System.out.println("Some mail took too long");
       }
       catch (InterruptedException e){
           System.out.println(e.getLocalizedMessage());
       }


    }
}
