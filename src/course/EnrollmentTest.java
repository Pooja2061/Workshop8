import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class EnrollmentTest {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/your_database_name";
        String username = "root";
        String password = "your_password";
        
        try (Connection connection = DriverManager.getConnection(url, username, password);
             Scanner scanner = new Scanner(System.in)) {
            
            // Create EnrollmentDAO instance
            EnrollmentDAO enrollmentDAO = new EnrollmentDAO(connection);
            
            // Test data (make sure these exist in your database)
            // Students: student_id 1, 2, 3
            // Courses: course_id 101, 102, 103
            
            System.out.println("Testing Enrollment System...\n");
            
            // Test 1: Enroll student 1 in course 101
            System.out.println("Test 1: Enrolling student 1 in course 101");
            enrollmentDAO.enrollStudent(1, 101);
            
            // Test 2: Enroll student 1 in course 102
            System.out.println("\nTest 2: Enrolling student 1 in course 102");
            enrollmentDAO.enrollStudent(1, 102);
            
            // Test 3: Try duplicate enrollment (should fail)
            System.out.println("\nTest 3: Trying duplicate enrollment");
            enrollmentDAO.enrollStudent(1, 101);
            
            // Test 4: Get courses for student 1
            System.out.println("\nTest 4: Courses for student 1:");
            List<Course> courses = enrollmentDAO.getCoursesByStudent(1);
            for (Course course : courses) {
                System.out.println("- " + course.getCourseName() + " (" + course.getCredits() + " credits)");
            }
            
            // Test 5: Display all enrollments
            System.out.println("\nTest 5: All enrollments:");
            enrollmentDAO.displayAllEnrollments();
            
            // Test 6: Remove enrollment
            System.out.println("\nTest 6: Removing student 1 from course 102");
            enrollmentDAO.removeEnrollment(1, 102);
            
            // Test 7: Display enrollments again
            System.out.println("\nTest 7: All enrollments after removal:");
            enrollmentDAO.displayAllEnrollments();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
