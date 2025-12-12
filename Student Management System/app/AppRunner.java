package app;

import services.StudentService;
import java.util.Scanner;

public class AppRunner {

    public static void run() {
        StudentService s = new StudentService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== STUDENT REGISTRATION SYSTEM ===");
            System.out.println("1. Add Student");
            System.out.println("2. Register Courses");
            System.out.println("3. Print Student Report");
            System.out.println("4. Print All Students");
            System.out.println("0. Exit");

            System.out.print("Choice: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1" -> s.addStudent();
                case "2" -> s.registerCourses();
                case "3" -> s.printStudentReport();
                case "4" -> s.printAllStudents();
                case "0" -> { System.out.println("Goodbye!"); return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
