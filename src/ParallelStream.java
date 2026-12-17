import java.util.concurrent.ConcurrentHashMap;

public class ParallelStream {

    public static void main(String[] args) {

        //Create student-course registration records
        ConcurrentHashMap<String, String> registrations = new ConcurrentHashMap<>();

        String[] courses = { "CS101", "CS102", "CS103", "CS104", "CS105"};

        //Add 50 student-course records
        for (int i = 1; i <= 50; i++) {

            String studentID = String.format("S%03d", i);
            String courseCode = courses[(i - 1) % 5];

            registrations.put(studentID, courseCode);
        }

        //Count registrations for each course
        System.out.println("=== REGISTRATION COUNT FOR EACH COURSE ===");

        ConcurrentHashMap<String, Long> courseTotals = new ConcurrentHashMap<>();

        for (String course : courses) {

            long total = registrations.values()
                    .parallelStream()
                    .filter(c -> c.equals(course))
                    .count();

            courseTotals.put(course, total);
            System.out.println(course + " : " + total);
        }

        //Identify the most popular course
        System.out.println("\n=== MOST POPULAR COURSE ===");

        courseTotals.entrySet()
                .stream()
                .max((a, b) -> a.getValue().compareTo(b.getValue()))
                .ifPresent(entry ->
                        System.out.println(entry.getKey() + " : " + entry.getValue() + " registrations"));

        //Display thread names during processing
        System.out.println("\n=== THREAD NAMES DURING PROCESSING ===");

        registrations.entrySet()
                .parallelStream()
                .forEach(entry -> {
                    System.out.println(Thread.currentThread().getName() + " processing " + entry.getKey() + " - " + entry.getValue());

                });
    }
}
