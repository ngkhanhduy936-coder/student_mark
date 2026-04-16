import java.util.LinkedList;
import java.util.Scanner;
import java.util.InputMismatchException;

// ==================== STUDENT CLASS ====================
class Student {
    private String id;
    private String name;
    private double marks;
    private String rank;

    public Student(String id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
        this.rank = calculateRank(marks);
    }

    private String calculateRank(double marks) {
        if (marks < 5.0) return "Fail";
        if (marks < 6.5) return "Medium";
        if (marks < 7.5) return "Good";
        if (marks < 9.0) return "Very Good";
        return "Excellent";
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getMarks() { return marks; }
    public String getRank() { return rank; }

    public void setMarks(double marks) {
        if (marks < 0 || marks > 10)
            throw new IllegalArgumentException("Marks must be between 0.0 and 10.0");
        this.marks = marks;
        this.rank = calculateRank(marks);
    }

    @Override
    public String toString() {
        return String.format("ID: %-10s | Name: %-20s | Marks: %-5.1f | Rank: %-10s",
                id, name, marks, rank);
    }
}

// ==================== STUDENT MANAGEMENT ADT (using LinkedList) ====================
class StudentManagement {
    private LinkedList<Student> students;

    public StudentManagement() {
        students = new LinkedList<>();
    }

    public void addStudent(Student s) {
        if (s == null) {
            System.out.println("Error: Cannot add null student.");
            return;
        }
        students.add(s);
        System.out.println("Student added successfully.");
    }

    public boolean deleteStudent(String id) {
        if (id == null || id.trim().isEmpty()) {
            System.out.println("Error: Invalid ID format.");
            return false;
        }
        boolean removed = students.removeIf(s -> s.getId().equalsIgnoreCase(id));
        if (removed) {
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Error: No student found with ID " + id);
        }
        return removed;
    }

    public Student searchById(String id) {
        if (id == null || id.trim().isEmpty()) {
            System.out.println("Error: Invalid ID format.");
            return null;
        }
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id))
                return s;
        }
        System.out.println("Error: Student ID " + id + " not found.");
        return null;
    }

    public void sortByMarks() {
        if (students.isEmpty()) {
            System.out.println("The student list is empty. Nothing to sort.");
            return;
        }
        // Uses TimSort (hybrid of Merge Sort and Insertion Sort, similar efficiency to Quick Sort)
        students.sort((s1, s2) -> Double.compare(s2.getMarks(), s1.getMarks()));
        System.out.println("List sorted by marks (descending).");
    }

    public void displayAll() {
        if (students.isEmpty()) {
            System.out.println("The student list is currently empty.");
            return;
        }
        System.out.println("\n--- STUDENT LIST ---");
        for (Student s : students) {
            System.out.println(s);
        }
        System.out.println("Total students: " + students.size() + "\n");
    }

    public boolean isEmpty() { return students.isEmpty(); }
    public int size() { return students.size(); }
}

// ==================== MAIN CLASS WITH ERROR HANDLING ====================
public class Main {
    private static StudentManagement manager = new StudentManagement();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== STUDENT MANAGEMENT SYSTEM ===");
        System.out.println("Soft Development ABK\n");

        int choice = -1;
        while (choice != 0) {
            displayMenu();
            choice = readIntChoice();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: manager.displayAll(); break;
                case 3: manager.sortByMarks(); break;
                case 4: searchStudent(); break;
                case 5: deleteStudent(); break;
                case 0: System.out.println("Exiting system. Goodbye!"); break;
                default: System.out.println("Invalid choice. Please enter 0-5.");
            }
        }
        sc.close();
    }

    private static void displayMenu() {
        System.out.println("\n========== MENU ==========");
        System.out.println("1. Add Student");
        System.out.println("2. Display All Students");
        System.out.println("3. Sort by Marks (Quick Sort)");
        System.out.println("4. Search Student by ID");
        System.out.println("5. Delete Student by ID");
        System.out.println("0. Exit");
        System.out.print("Your choice: ");
    }

    private static int readIntChoice() {
        int choice = -1;
        try {
            choice = sc.nextInt();
            sc.nextLine(); // clear buffer
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter a numeric value (0-5).");
            sc.nextLine(); // discard invalid input
        }
        return choice;
    }

    private static void addStudent() {
        System.out.println("\n--- ADD NEW STUDENT ---");
        System.out.print("Enter Student ID: ");
        String id = sc.nextLine().trim();
        if (id.isEmpty()) {
            System.out.println("Error: ID cannot be empty.");
            return;
        }

        System.out.print("Enter Student Full Name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Error: Name cannot be empty.");
            return;
        }

        double marks = 0;
        boolean valid = false;
        while (!valid) {
            System.out.print("Enter Marks (0.0 - 10.0): ");
            try {
                marks = sc.nextDouble();
                sc.nextLine();
                if (marks < 0 || marks > 10) {
                    System.out.println("Error: Marks must be between 0.0 and 10.0.");
                } else {
                    valid = true;
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Marks must be a number (e.g., 7.5).");
                sc.nextLine();
            }
        }

        Student newStudent = new Student(id, name, marks);
        manager.addStudent(newStudent);
    }

    private static void searchStudent() {
        System.out.println("\n--- SEARCH STUDENT BY ID ---");
        System.out.print("Enter Student ID: ");
        String id = sc.nextLine().trim();
        if (id.isEmpty()) {
            System.out.println("Error: ID cannot be empty.");
            return;
        }
        Student found = manager.searchById(id);
        if (found != null) {
            System.out.println("Student found:\n" + found);
        }
    }

    private static void deleteStudent() {
        System.out.println("\n--- DELETE STUDENT BY ID ---");
        if (manager.isEmpty()) {
            System.out.println("Cannot delete: The student list is empty.");
            return;
        }
        System.out.print("Enter Student ID to delete: ");
        String id = sc.nextLine().trim();
        if (id.isEmpty()) {
            System.out.println("Error: ID cannot be empty.");
            return;
        }
        manager.deleteStudent(id);
    }
}