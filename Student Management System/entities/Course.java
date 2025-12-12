package entities;

public class Course {
    private final Integer courseId;
    private final String courseName;
    private final Integer creditHours;

    public Course(Integer courseId, String courseName, Integer creditHours) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.creditHours = creditHours;
    }

    public Integer getCourseId() { return courseId; }
    public String getCourseName() { return courseName; }
    public Integer getCreditHours() { return creditHours; }
}
