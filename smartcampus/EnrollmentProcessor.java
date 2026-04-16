package smartcampus;

import java.util.List;
import java.util.Map;

public class EnrollmentProcessor implements Runnable {
    private Student student;
    private Course course;
    private Map<Integer, List<Course>> enrollments;

    public EnrollmentProcessor(Student student, Course course, Map<Integer, List<Course>> enrollments) {
        this.student = student;
        this.course = course;
        this.enrollments = enrollments;
    }

    @Override
    public void run() {
        try {
            System.out.println(Thread.currentThread().getName() + " - Processing enrollment for Student "
                    + student.getName() + " into Course " + course.getCourseName() + "...");
            // Simulate processing time
            Thread.sleep(2000);

            // Thread-safe update using synchronized block on the map key list if needed,
            // or concurrent structures. We assume 'enrollments' is already managed safely.
            synchronized (enrollments) {
                enrollments.computeIfAbsent(student.getStudentId(), k -> new java.util.ArrayList<>()).add(course);
            }

            System.out.println(Thread.currentThread().getName() + " - Enrollment SUCCESS: " + student.getName()
                    + " is now enrolled in " + course.getCourseName());
        } catch (InterruptedException e) {
            System.err.println(
                    Thread.currentThread().getName() + " - Enrollment processing interrupted for " + student.getName());
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            System.err.println(Thread.currentThread().getName() + " - Error processing enrollment: " + e.getMessage());
        }
    }
}
