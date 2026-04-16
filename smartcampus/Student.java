package smartcampus;

import java.io.Serializable;

public class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    private int studentId;
    private String name;
    private String email;

    public Student(int studentId, String name, String email) throws InvalidInputException {
        if (studentId <= 0) {
            throw new InvalidInputException("Student ID must be positive.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidInputException("Student name cannot be empty.");
        }
        if (email == null || !email.contains("@")) {
            throw new InvalidInputException("Invalid email format.");
        }
        this.studentId = studentId;
        this.name = name;
        this.email = email;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Student[ID=" + studentId + ", Name='" + name + "', Email='" + email + "']";
    }
}
