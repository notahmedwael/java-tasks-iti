package entities;

import interfaces.RegisterCourse;
import java.util.ArrayList;

public class Student implements RegisterCourse {

    private final Integer studentId;
    private final String name;
    private final ArrayList<CourseRegistration> registrations;

    public Student(Integer studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        this.registrations = new ArrayList<>();
    }

    public Integer getStudentId() { return studentId; }
    public String getName() { return name; }
    public ArrayList<CourseRegistration> getRegistrations() { return registrations; }

    @Override
    public void registerCourse(Course course, Double grade) {
        registrations.add(new CourseRegistration(course, grade));
        System.out.println("Registered: " + course.getCourseName());
    }

    public void printReport() {
        System.out.println("\n========== STUDENT REPORT ==========");
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("====================================");

        if (registrations.isEmpty()) {
            System.out.println("No courses registered.");
        } else {
            System.out.println("Registered Courses:");
            for (CourseRegistration reg : registrations) {
                System.out.println("  - " + reg.course.getCourseName()
                        + " | Grade: " + reg.grade);
            }
        }

        System.out.println("====================================\n");
    }


    public static class CourseRegistration {
        private final Course course;
        private final Double grade;

        public CourseRegistration(Course course, Double grade) {
            this.course = course;
            this.grade = grade;
        }

        public Course getCourse() { return course; }
        public Double getGrade() { return grade; }
    }
}
