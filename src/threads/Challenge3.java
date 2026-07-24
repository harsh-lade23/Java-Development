package threads;


/*

Challenge 3: The Assembly Line (Hard)
Concepts: wait(), notifyAll(), Thread Communication
Real-World Scenario: This is the infamous Producer-Consumer Problem. It is used everywhere in computer science, from streaming Netflix video buffers to Kafka message queues.

The Task:

Create a Buffer class that holds a simple List<String> of items. The maximum capacity of the buffer is 5 items.

Create a produce() method. If the buffer is full (size == 5), the producer must wait(). If it has space, add an item (e.g., "Item-X"), print "Produced Item-X", and notifyAll() the consumers.

Create a consume() method. If the buffer is empty (size == 0), the consumer must wait(). If it has items, remove the first item, print "Consumed Item-X", and notifyAll() the producers.

In main, start 2 Producer Threads (endlessly creating items) and 3 Consumer Threads (endlessly eating items). Let them run forever.

Success Check: The program should run endlessly without crashing (no IndexOutOfBounds exceptions), and the buffer size should never go above 5 or below 0.
 */


import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class Buffer {
    List<String> container;
    int CAPACITY = 5;

    Buffer() {
        container = new ArrayList<>();
    }

    public synchronized void produce(String item) {
        while (container.size() == CAPACITY) {
            try {
                System.out.println(Thread.currentThread().getName() + ": waiting in consumer");

                wait();

            } catch (InterruptedException e) {
                System.out.println(e.getLocalizedMessage());
            }
            if (container.size() != CAPACITY) break;
        }

        container.add(item);
        System.out.println(Thread.currentThread().getName() + ": produced " + item + ", container size = " + container.size());

        notifyAll();

    }

    public synchronized void consume() {
        while (container.isEmpty()) {
            try {
                System.out.println(Thread.currentThread().getName() + ": waiting in consumer");
                wait();
            } catch (InterruptedException e) {
                System.out.println(e.getLocalizedMessage());
            }
            if (!container.isEmpty()) break;

        }

        container.removeLast();
        System.out.println(Thread.currentThread().getName() + ": Consumed" + ", container size = " + container.size());

        notifyAll();

    }
}

public class Challenge3 {
    public static void main(String[] args) {
        Buffer buff = new Buffer();
        Runnable consumerTask = () -> {
            while (true) {
                buff.consume();
                try {
                    Thread.sleep(900);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };
        Runnable producerTask = () -> {
            while (true) buff.produce("new item");
        };
        Thread consumer1 = new Thread(consumerTask);
        Thread consumer2 = new Thread(consumerTask);
        Thread consumer3 = new Thread(consumerTask);
        Thread producer1 = new Thread(producerTask);
        Thread producer2 = new Thread(producerTask);

        consumer1.start();
        consumer2.start();
        consumer3.start();
        producer1.start();
        producer2.start();

    }
}
