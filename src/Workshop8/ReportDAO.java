package Workshop8;

import java.util.List;
import java.util.Map;

public interface ReportDAO {

    StudentReport generateStudentReport(int studentId);

    Map<Course, Double> generateCourseAttendanceReport(int courseId);

    List<Student> getDefaulterList(double minAttendance);
}
