package threads;


/*
Challenge 2: The Flash Sale (Medium)
Concepts: Shared state, synchronized blocks, Race Conditions
Real-World Scenario: Flipkart or Amazon drops a new iPhone. There are only 10 phones in stock, but 10,000 people click "Buy" at the exact same millisecond.

The Task:

Create a Store class with an integer stock = 10.

Write a method purchasePhone(String customerName).

Inside the method, check if stock > 0. If yes, sleep for 10 milliseconds (simulating database check), then decrease stock by 1, and print "[customerName] bought a phone! Stock left: " + stock. If no, print "[customerName] failed. Out of stock."

In your main method, create 100 threads that all try to call purchasePhone() on the same Store object at the exact same time.

The Catch: If you don't use synchronized properly, you will sell 15 phones even though you only have 10 (a massive real-world bug).

Success Check: Ensure exactly 10 users get a phone, the stock never drops below 0, and the lock is as small/efficient as possible.
 */


import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

class Store{
    int stock = 10;
    int purchased =0;

    final private Object object = new Object();

    public void  purchaseObjectPhone(String customer){
        synchronized (object){
            if(stock> 0) {

                System.out.println("Bought I phone Successfully by "+customer);
                try {
                    Thread.sleep(20);
                }
                catch (InterruptedException e){
                    System.out.println(e.getLocalizedMessage());
                }
                stock--;
                purchased++;
            }
            else {
                System.out.println("Oops! Product out of stock");
            }

        }

    }
    public  synchronized  void purchasePhone (String customer){
            if(stock> 0) {

                System.out.println("Bought I phone Successfully by "+customer);
                try {
                    Thread.sleep(20);
                }
                catch (InterruptedException e){
                    System.out.println(e.getLocalizedMessage());
                }
                stock--;
                purchased++;

            }
            else {
                System.out.println("Oops! Product out of stock");
            }



    }
    public void  purchasePhoneWithoutSynchronization(String customer){

        if(stock> 0) {

            System.out.println("Bought I phone Successfully by "+customer);
            try {
                Thread.sleep(200);
            }
            catch (InterruptedException e){
                System.out.println(e.getLocalizedMessage());
            }
            stock--;
            purchased++;

        }
        else {
            System.out.println("Oops! Product out of stock");
        }



    }
}
public class Challenge2 {


    public static void main(String[] args) {
        Store store = new Store();
        ExecutorService service = Executors.newCachedThreadPool();


        for (int i =0; i<100; i++) {
            int finalI = i;
            service.execute(
                    () -> store.purchasePhone("Cust_" + finalI)
            );

        }
        service.shutdown();

        try {
            if(service.awaitTermination(1, TimeUnit.MINUTES)) System.out.println(store.purchased+ " Phone purchased, current status = "+ store.stock);
            else {
                System.out.println("some purchase failed -> current stock ="+store.stock+", purchased = "+ store.purchased);
            }
        }
        catch (InterruptedException e){
            System.out.println(e.getLocalizedMessage());
        }



    }
}
