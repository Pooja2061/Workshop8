package Main; 
import student.Student;
import student.StudentDAO;
import course.Course;
import course.CourseDAO;
import course.EnrollmentDAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Update these 3 lines with your database details
        String url = "jdbc:mysql://localhost:3306/student_management"; 
        String user = "root";
        String password = "";

        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Database Connected!");

            // Initialize DAOs
            StudentDAO studentDAO = new StudentDAO(conn);
            CourseDAO courseDAO = new CourseDAO(conn);
            EnrollmentDAO enrollmentDAO = new EnrollmentDAO(conn);

            // 1. Create and Add a Student
            Student s1 = new Student(0, "Sam Smith", "ROLL-001", "sam@example.com");
            studentDAO.addStudent(s1);

            // 2. Create and Add a Course
            Course c1 = new Course(0, "Database Systems", 3);
            courseDAO.addCourse(c1);

            // 3. Enroll the student (Mapping)
            // Note: We use 1, 1 assuming these are the first records in your DB
            boolean isEnrolled = enrollmentDAO.enrollStudent(1, 1);
            
            if (isEnrolled) {
                System.out.println("✅ Student linked to Course successfully!");
                
                // 4. Verify the mapping
                List<Course> enrolledCourses = enrollmentDAO.getCoursesByStudent(1);
                for (Course c : enrolledCourses) {
                    System.out.println("Enrolled in: " + c.getCourseName());
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
