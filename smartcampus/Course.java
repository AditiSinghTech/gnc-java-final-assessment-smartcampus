package smartcampus;

import java.io.Serializable;

public class Course implements Serializable {
    private static final long serialVersionUID = 1L;

    private int courseId;
    private String courseName;
    private double fee;

    public Course(int courseId, String courseName, double fee) throws InvalidInputException {
        if (courseId <= 0) {
            throw new InvalidInputException("Course ID must be positive.");
        }
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new InvalidInputException("Course name cannot be empty.");
        }
        if (fee < 0) {
            throw new InvalidInputException("Course fee cannot be negative.");
        }
        this.courseId = courseId;
        this.courseName = courseName;
        this.fee = fee;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public double getFee() {
        return fee;
    }

    public void setFee(double fee) {
        this.fee = fee;
    }

    @Override
    public String toString() {
        return "Course[ID=" + courseId + ", Name='" + courseName + "', Fee=$" + fee + "]";
    }
}
