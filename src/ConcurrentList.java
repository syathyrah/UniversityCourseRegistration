import java.util.concurrent.CopyOnWriteArrayList;

public class ConcurrentList {
    public static void main(String[] args) {

        //Create a CopyOnWriteArrayList
        CopyOnWriteArrayList<String> registration = new CopyOnWriteArrayList<>();

        //Add 50 course registration records
        registration.add("CS101");
        registration.add("CS102");
        registration.add("CS103");
        registration.add("CS104");
        registration.add("CS105");
        registration.add("CS101");
        registration.add("CS102");
        registration.add("CS103");
        registration.add("CS104");
        registration.add("CS105");

        registration.add("CS101");
        registration.add("CS102");
        registration.add("CS103");
        registration.add("CS104");
        registration.add("CS105");
        registration.add("CS101");
        registration.add("CS102");
        registration.add("CS103");
        registration.add("CS104");
        registration.add("CS105");

        registration.add("CS101");
        registration.add("CS102");
        registration.add("CS103");
        registration.add("CS104");
        registration.add("CS105");
        registration.add("CS101");
        registration.add("CS102");
        registration.add("CS103");
        registration.add("CS104");
        registration.add("CS105");

        registration.add("CS101");
        registration.add("CS102");
        registration.add("CS103");
        registration.add("CS104");
        registration.add("CS105");
        registration.add("CS101");
        registration.add("CS102");
        registration.add("CS103");
        registration.add("CS104");
        registration.add("CS105");

        registration.add("CS101");
        registration.add("CS102");
        registration.add("CS103");
        registration.add("CS104");
        registration.add("CS105");
        registration.add("CS101");
        registration.add("CS102");
        registration.add("CS103");
        registration.add("CS104");
        registration.add("CS105");

        //Display all registration records
        System.out.println("=== COURSE REGISTRATION RECORDS ===");

        for (int i = 0; i < registration.size(); i++) {
            System.out.println("Registration " + (i + 1) + ": " + registration.get(i));
        }

        //Display total registration requests
        System.out.println("\nTotal registration requests: " + registration.size());

        //Check whether a specific course exists
        String searchCourse = "CS101";

        System.out.println("\nDoes " + searchCourse + " exist? " + registration.contains(searchCourse));

        //Retrieve registration at index position 10
        System.out.println("\nRegistration at index 10: " + registration.get(10));

    }
}
