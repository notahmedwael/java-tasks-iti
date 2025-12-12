package services;

import entities.Course;
import entities.Student;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentService {

    private final ArrayList<Student> students = new ArrayList<>();
    private final ArrayList<Course> courses = new ArrayList<>();
    private final Scanner sc = new Scanner(System.in);

    public StudentService() {
        initializeCourses();
    }

    private void initializeCourses() {
        courses.add(new Course(101, "OOP", 3));
        courses.add(new Course(102, "Data Structures", 4));
        courses.add(new Course(103, "Databases", 3));
        courses.add(new Course(104, "Web Development", 3));
        courses.add(new Course(105, "Operating Systems", 4));
    }
    
    // Add student
    public void addStudent() {
        Integer id = readInt();
        if (id == null) return;

        if (findStudent(id) != null) {
            System.out.println("Student ID already exists!");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty() || !name.matches("[A-Za-z]+( [A-Za-z]+)*")) {
            System.out.println("Invalid name! Only letters allowed and cannot be empty.");
            return;
        }

        students.add(new Student(id, name));
        System.out.println("Student added successfully!");
    }

    // Register courses
    public void registerCourses() {
        if (students.isEmpty()) {
            System.out.println("No students available. Add a student first!");
            return;
        }

        Integer id = readInt();
        if (id == null) return;

        Student st = findStudent(id);
        if (st == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.println("\nAvailable Courses:");
        courses.forEach(c -> System.out.println(c.getCourseId() + " - " + c.getCourseName() + " (" + c.getCreditHours() + " credits)"));

        System.out.print("Enter course IDs separated by commas: ");
        String line = sc.nextLine().trim();

        if (line.isEmpty()) {
            System.out.println("No course IDs entered. Aborting registration.");
            return;
        }

        String[] tokens = line.split(",");
        for (String t : tokens) {
            String token = t.trim();
            if (token.isEmpty()) {
                System.out.println("Empty course ID skipped.");
                continue;
            }

            Integer cid;
            try {
                cid = Integer.valueOf(token);
            } catch (NumberFormatException e) {
                System.out.println("Invalid course ID: " + token);
                continue;
            }

            Course course = findCourse(cid);
            if (course == null) {
                System.out.println("Course ID " + cid + " not found!");
                continue;
            }

            // Check for duplicate registration
            boolean alreadyRegistered = st.getRegistrations().stream()
                    .anyMatch(reg -> reg.getCourse().getCourseId().equals(cid));
            if (alreadyRegistered) {
                System.out.println("Already registered in: " + course.getCourseName());
                continue;
            }

            Double grade = readDouble("Enter grade for " + course.getCourseName() + ": ");
            if (grade == null) {
                System.out.println("Skipping course...");
                continue;
            }

            st.registerCourse(course, grade);
        }
    }

    // Print single student report
    public void printStudentReport() {
        Student st = findStudent(readInt());
        if (st != null) st.printReport();
        else System.out.println("Student not found!");
    }

    // Print all students
    public void printAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students available!");
            return;
        }

        System.out.println("\n=== ALL STUDENTS ===");
        students.forEach(s ->
                System.out.println("ID: " + s.getStudentId()
                        + " | Name: " + s.getName()
                        + " | Courses Registered: " + s.getRegistrations().size())
        );
    }

    // Helper Methods
    private Student findStudent(Integer id) {
        return students.stream()
                .filter(s -> s.getStudentId().equals(id))
                .findFirst()
                .orElse(null);
    }

    private Course findCourse(Integer id) {
        return courses.stream()
                .filter(c -> c.getCourseId().equals(id))
                .findFirst()
                .orElse(null);
    }

    private Integer readInt() {
        System.out.print("Enter Student ID: ");
        String line = sc.nextLine().trim();
        if (line.isEmpty()) {
            System.out.println("Input cannot be empty.");
            return null;
        }

        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number input!");
            return null;
        }
    }

    private Double readDouble(String msg) {
        System.out.print(msg);
        String line = sc.nextLine().trim();
        if (line.isEmpty()) {
            System.out.println("Input cannot be empty.");
            return null;
        }

        try {
            return Double.parseDouble(line);
        } catch (NumberFormatException e) {
            System.out.println("Invalid grade input!");
            return null;
        }
    }
}
