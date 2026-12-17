import java.util.concurrent.ConcurrentLinkedQueue;

public class ConcurrentQueue {

    public static void main(String[] args) {

        //Create a ConcurrentLinkedQueue
        ConcurrentLinkedQueue<String> requests = new ConcurrentLinkedQueue<>();

        //Add registration requests into the queue
        requests.offer("S001 - CS101");
        requests.offer("S002 - CS102");
        requests.offer("S003 - CS103");
        requests.offer("S004 - CS104");
        requests.offer("S005 - CS105");

        //Display all registration requests
        System.out.println("=== REGISTRATION REQUESTS ===");

        for(String request : requests) {
            System.out.println(request);
        }

        //Display the first request without removing it
        System.out.println("\n=== FIRST REQUEST WAITING ===");
        System.out.println("First request: " + requests.peek());

        //Process and remove requests one by one
        System.out.println("\n=== PROCESSING REGISTRATION REQUESTS ===");

        while (!requests.isEmpty()) {

            String request = requests.poll();

            System.out.println("Processing: " + request);
        }

        //Check whether the queue is empty
        System.out.println("\n=== QUEUE STATUS ===");
        System.out.println("Is queue empty? " + requests.isEmpty());
    }
}
