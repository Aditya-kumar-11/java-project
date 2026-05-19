import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private String id;
    private String name;
    private int age; 
    private String course;

    public Student(String id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    public String getId() { 
        return id; 
    }
    
    public String getName() { 
        return name; 
    }
    
    public int getAge() { 
        return age; 
    }
    
    public String getCourse() { 
        return course; 
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Age: " + age + " | Course: " + course;
    }
}

public class StudentManagementSystem {
    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        // Mock data to test with initially
        students.add(new Student("101", "Rahul Sharma", 20, "BTech CSE"));
        students.add(new Student("102", "Priya Patel", 21, "BCA"));

        boolean running = true;
        while (running) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add a new student");
            System.out.println("2. Display all students");
            System.out.println("3. Search student by ID");
            System.out.println("4. Remove a student");
            System.out.println("5. Exit");
            System.out.print("Choose an option (1-5): ");

            int choice = input.nextInt();
            input.nextLine(); 

            switch (choice) {
                case 1:
                    addNewStudent();
                    break;
                case 2:
                    displayAllStudents();
                    break;
                case 3:
                    searchStudentById();
                    break;
                case 4:
                    removeStudent();
                    break;
                case 5:
                    System.out.println("Exiting application... Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice! Please pick a number between 1 and 5.");
            }
        }
    }

    private static void addNewStudent() {
        System.out.print("Enter Student ID: ");
        String id = input.nextLine();

   
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id)) {
                System.out.println("Error: A student with ID " + id + " already exists.");
                return;
            }
        }

        System.out.print("Enter Full Name: ");
        String name = input.nextLine();

        System.out.print("Enter Age: ");
        int age = input.nextInt();
        input.nextLine(); 

        System.out.print("Enter Course: ");
        String course = input.nextLine();

        students.add(new Student(id, name, age, course));
        System.out.println("Success: Student registered successfully!");
    }

    private static void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("The list is currently empty.");
            return;
        }

        System.out.println("\n--- Registered Students List ---");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    private static void searchStudentById() {
        System.out.print("Enter the ID to search: ");
        String id = input.nextLine();

        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id)) {
                System.out.println("\nStudent found details:");
                System.out.println(s);
                return;
            }
        }
        System.out.println("No records found for ID: " + id);
    }

    private static void removeStudent() {
        System.out.print("Enter Student ID to remove: ");
        String id = input.nextLine();

        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id)) {
                students.remove(s);
                System.out.println("Student record deleted successfully.");
                return;
            }
        }
        System.out.println("Could not delete. ID " + id + " not found.");
    }
}