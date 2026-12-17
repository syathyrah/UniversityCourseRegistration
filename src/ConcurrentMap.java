import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentMap {

    //Create a ConcurrentHashMap
    public static ConcurrentHashMap<String, String> registrations = new ConcurrentHashMap<>();

    //Method to create 50 student-course records
    public static void createRecords() {

        String[] courses = {"CS101", "CS102", "CS103", "CS104", "CS105"};

        for (int i = 1; i <= 50; i++) {

            String studentID = String.format("S%03d", i);
            String courseCode = courses[(i - 1) % 5];

            registrations.put(studentID, courseCode);
        }
    }

    public static void main(String[] args) {

        //Add 50 student-course records
        createRecords();

        //Display all registrations
        System.out.println("=== ALL STUDENT REGISTRATIONS ===");

        registrations.forEach((studentID, courseCode) ->
                System.out.println(studentID + " : " + courseCode));

        //Display total number of registrations
        System.out.println("\nTotal registrations: " + registrations.size());

        //Retrieve the course registered by a specific student
        System.out.println("\n=== RETRIEVE STUDENT COURSE ===");

        String studentID = "S005";

        System.out.println(studentID + " registered for: " + registrations.get(studentID));

        //Update the course of a student
        System.out.println("\n=== UPDATE STUDENT COURSE ===");

        registrations.replace("S005", "CS101");

        System.out.println("Updated S005 course: " + registrations.get("S005"));

        //Check whether a student ID exists
        System.out.println("\n=== CHECK STUDENT ID ===");

        System.out.println("Does S010 exist? " + registrations.containsKey("S010"));

        //Remove a student registration
        System.out.println("\n=== REMOVE STUDENT REGISTRATION ===");

        registrations.remove("S050");

        System.out.println("S050 registration removed.");

        //Display all registrations after removal
        System.out.println("\n=== REGISTRATIONS AFTER REMOVAL ===");

        registrations.forEach((id, course) ->
                System.out.println(id + " : " + course));

        System.out.println("\nTotal registrations after removal: " + registrations.size());
    }
}
