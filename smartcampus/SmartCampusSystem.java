package smartcampus;

import java.io.*;
import java.util.*;

public class SmartCampusSystem {
    private static Map<Integer, Student> students = new HashMap<>();
    private static Map<Integer, Course> courses = new HashMap<>();
    private static Map<Integer, List<Course>> enrollments = new HashMap<>();

    // File paths for persistence
    private static final String STUDENTS_FILE = "students.dat";
    private static final String COURSES_FILE = "courses.dat";
    private static final String ENROLLMENTS_FILE = "enrollments.dat";

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("   Welcome to SmartCampus System    ");
        System.out.println("   Author: Aditi Singh      ");
        System.out.println("==========================================");

        // Load data on startup
        loadData();

        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        while (choice != 6) {
            System.out.println("\n----------- MAIN MENU -----------");
            System.out.println("1. Add Student");
            System.out.println("2. Add Course");
            System.out.println("3. Enroll Student");
            System.out.println("4. View Students");
            System.out.println("5. View Enrollments");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            try {
                switch (choice) {
                    case 1:
                        addStudent(scanner);
                        break;
                    case 2:
                        addCourse(scanner);
                        break;
                    case 3:
                        enrollStudent(scanner);
                        break;
                    case 4:
                        viewStudents();
                        break;
                    case 5:
                        viewEnrollments();
                        break;
                    case 6:
                        System.out.println("Saving data and shutting down...");
                        saveData();
                        System.out.println("Thank you for using SmartCampus System.");
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
        }

        scanner.close();
    }

    private static void addStudent(Scanner sc) {
        try {
            System.out.print("Enter Student ID: ");
            int id = Integer.parseInt(sc.nextLine());
            if (students.containsKey(id)) {
                System.out.println("Student ID already exists!");
                return;
            }

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            Student student = new Student(id, name, email);
            students.put(id, student);
            System.out.println("Student added successfully!");
        } catch (NumberFormatException e) {
            System.out.println("Error: Student ID must be an integer.");
        } catch (InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void addCourse(Scanner sc) {
        try {
            System.out.print("Enter Course ID: ");
            int id = Integer.parseInt(sc.nextLine());
            if (courses.containsKey(id)) {
                System.out.println("Course ID already exists!");
                return;
            }

            System.out.print("Enter Course Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Fee: ");
            double fee = Double.parseDouble(sc.nextLine());

            Course course = new Course(id, name, fee);
            courses.put(id, course);
            System.out.println("Course added successfully!");
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid numeric input.");
        } catch (InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void enrollStudent(Scanner sc) {
        try {
            System.out.print("Enter Student ID: ");
            int studentId = Integer.parseInt(sc.nextLine());

            if (!students.containsKey(studentId)) {
                System.out.println("Error: Student not found.");
                return;
            }

            System.out.print("Enter Course ID: ");
            int courseId = Integer.parseInt(sc.nextLine());

            if (!courses.containsKey(courseId)) {
                System.out.println("Error: Course not found.");
                return;
            }

            Student s = students.get(studentId);
            Course c = courses.get(courseId);

            // Check if already enrolled
            List<Course> enrolledCourses = enrollments.get(studentId);
            if (enrolledCourses != null && enrolledCourses.contains(c)) {
                System.out.println("Student is already enrolled in this course.");
                return;
            }

            // Start Thread for Enrollment Processing
            EnrollmentProcessor processor = new EnrollmentProcessor(s, c, enrollments);
            Thread t = new Thread(processor);
            t.start();
            System.out.println("Enrollment request submitted and processing asynchronously.");

        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid numeric input.");
        }
    }

    private static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\n--- Students List ---");
        for (Student s : students.values()) {
            System.out.println(s);
        }
    }

    private static void viewEnrollments() {
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found.");
            return;
        }
        System.out.println("\n--- Enrollments ---");
        for (Map.Entry<Integer, List<Course>> entry : enrollments.entrySet()) {
            Student s = students.get(entry.getKey());
            System.out.println("Student: " + s.getName() + " (ID: " + s.getStudentId() + ")");
            System.out.println("Enrolled Courses:");
            for (Course c : entry.getValue()) {
                System.out.println("  - " + c.getCourseName());
            }
            System.out.println("-------------------");
        }
    }

    @SuppressWarnings("unchecked")
    private static void loadData() {
        try (ObjectInputStream sIn = new ObjectInputStream(new FileInputStream(STUDENTS_FILE));
                ObjectInputStream cIn = new ObjectInputStream(new FileInputStream(COURSES_FILE));
                ObjectInputStream eIn = new ObjectInputStream(new FileInputStream(ENROLLMENTS_FILE))) {

            students = (Map<Integer, Student>) sIn.readObject();
            courses = (Map<Integer, Course>) cIn.readObject();
            enrollments = (Map<Integer, List<Course>>) eIn.readObject();

            System.out.println("Data loaded successfully.");
        } catch (FileNotFoundException e) {
            System.out.println("No past records found. Starting fresh.");
        } catch (Exception e) {
            System.out.println("Error loading files. Proceeding with empty context.");
        }
    }

    private static void saveData() {
        try (ObjectOutputStream sOut = new ObjectOutputStream(new FileOutputStream(STUDENTS_FILE));
                ObjectOutputStream cOut = new ObjectOutputStream(new FileOutputStream(COURSES_FILE));
                ObjectOutputStream eOut = new ObjectOutputStream(new FileOutputStream(ENROLLMENTS_FILE))) {

            sOut.writeObject(students);
            cOut.writeObject(courses);
            eOut.writeObject(enrollments);

            System.out.println("Data saved successfully.");
        } catch (Exception e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }
}
