package threads;


import java.util.concurrent.*;

/*
Challenge 4: The Flight Aggregator (Brutally Hard)
Concepts: Callable, Future, ExecutorService
Real-World Scenario: When you search for a flight on MakeMyTrip, the backend doesn't own the planes. It simultaneously fires API requests to AirIndia, Indigo, and Vistara,
waits for all of them to reply, finds the cheapest price, and returns it to the user.

The Task:

Create a thread pool of 3 workers.

Create three separate Callable<Integer> tasks.

Task 1 (AirIndia): Sleeps for 2 seconds, returns 8500.

Task 2 (Indigo): Sleeps for 3 seconds, returns 7200.

Task 3 (Vistara): Sleeps for 1 second, returns 9100.

submit() all three to the manager and catch their three Future<Integer> receipts.

Your main thread must wait to get the results from all three receipts.

Once all three are retrieved, the main thread compares them, prints out the cheapest price (7200), and calculates the total time taken.

Success Check: Because they run concurrently, the entire program should take exactly 3 seconds to finish (the time of the slowest API), not 6 seconds (2+3+1).
 */
public class Challenge4 {

    public static void main(String[] args) {

        ExecutorService service = Executors.newFixedThreadPool(3);

        Future<Integer> airIndiaPrice = service.submit(()->{
            System.out.println("Air India...");
            Thread.sleep(2000);
            return 8500;
        });
        Future<Integer> indigoPrice = service.submit(
                () ->{
                    System.out.println("Indigo...");
                    Thread.sleep(3000);
                    return 7200;
                }
        );
        Future<Integer> vistaraPrice = service.submit(
                () ->{
                    System.out.println("vistara...");
                    Thread.sleep(1500);
                    return 8200;
                }
        );
        int airIndia;
        int indigo;
        int vistara;
        try{
            airIndia = airIndiaPrice.get();
            indigo =indigoPrice.get();
            vistara = vistaraPrice.get();
        } catch (ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }

        service.shutdown();

        try {
            if(service.awaitTermination(10, TimeUnit.SECONDS)){
                System.out.println("Cheapest Price: "+Math.min(Math.min(airIndia, indigo), vistara));
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }


    }
}







