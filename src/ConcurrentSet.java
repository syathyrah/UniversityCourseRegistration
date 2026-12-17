import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentSet {
    public static void main(String[] args) {

        //Create a Concurrent Set
        Set<String> courseCodes = ConcurrentHashMap.newKeySet();

        //Add course codes into the Set
        courseCodes.add("CS101");
        courseCodes.add("CS102");
        courseCodes.add("CS103");
        courseCodes.add("CS104");
        courseCodes.add("CS105");

        //Attempt to add duplicate course codes
        System.out.println("=== ADD DUPLICATE COURSE CODES ===");

        System.out.println("Add CS101 again: " + courseCodes.add("CS101"));

        System.out.println("Add CS105 again: " + courseCodes.add("CS105"));

        //Display all unique course codes
        System.out.println("\n=== UNIQUE COURSE CODES ===");

        for (String code : courseCodes) {
            System.out.println(code);
        }

        // Check whether a course code exists
        String searchCourse = "CS103";

        System.out.println("\nDoes " + searchCourse + " exist? " + courseCodes.contains(searchCourse));

        //Remove one course code
        courseCodes.remove("CS105");

        System.out.println("\n=== AFTER REMOVING CS105 ===");

        for (String code : courseCodes) {
            System.out.println(code);
        }

        // Display total number of unique course codes
        System.out.println("\nTotal unique course codes: " + courseCodes.size());

    }
}
