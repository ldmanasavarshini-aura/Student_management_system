import java.util.ArrayList;
import java.util.Scanner;

class management{
    private String id;
    private String name;
    private int age;
    private String course;

    // Fixed: Capitalized 'S' to match the class name perfectly
    public management(String id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getCourse() { return course; }

    @Override
    public String toString() {
        return String.format("ID: %-8s | Name: %-20s | Age: %-5d | Course: %s", id, name, age, course);
    }
}

// Fixed: Small letter 's' to match your actual file name: studentmanagement.java
public class studentmanagement {
    private static final ArrayList<management> studentList = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        studentList.add(new management("S101", "Alex Morgan", 20, "Computer Science"));
        studentList.add(new management("S102", "Bella Chen", 21, "Electrical Engineering"));

        while (true) {
            System.out.println("\n=== STUDENT MANAGEMENT SYSTEM ===");
            System.out.println("1. Add New Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice (1-5): ");

            int choice = getValidIntegerInput();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    displayStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    deleteStudent();
                    break;
                case 5:
                    System.out.println("Exiting system.");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Range is 1-5.");
                    break;
            }
        }
    }

    private static void addStudent() {
        System.out.print("Enter ID: ");
        String id = scanner.nextLine().trim();
        if (findStudentById(id) != null) {
            System.out.println("Error: ID already exists.");
            return;
        }

        System.out.print("Enter Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Age: ");
        int age = getValidIntegerInput();

        System.out.print("Enter Course: ");
        String course = scanner.nextLine().trim();

        studentList.add(new management(id, name, age, course));
        System.out.println("Student added successfully.");
    }

    private static void displayStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        System.out.println("\n--- Records ---");
        for (management s : studentList) {
            System.out.println(s);
        }
    }

    private static void searchStudent() {
        System.out.print("Enter ID to search: ");
        String id = scanner.nextLine().trim();
        management s = findStudentById(id);
        if (s != null) {
            System.out.println("\nFound: " + s);
        } else {
            System.out.println("Student not found.");
        }
    }

    private static void deleteStudent() {
        System.out.print("Enter ID to delete: ");
        String id = scanner.nextLine().trim();
        management s = findStudentById(id);
        if (s != null) {
            studentList.remove(s);
            System.out.println("Deleted successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

    private static management findStudentById(String id) {
        for (management s : studentList) {
            if (s.getId().equalsIgnoreCase(id)) return s;
        }
        return null;
    }

    private static int getValidIntegerInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter a number: ");
            }
        }
    }
}