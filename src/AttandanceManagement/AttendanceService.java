package AttandanceManagement;

import java.time.LocalDate;

public class AttendanceService {

    private AttendanceDAO attendanceDAO = new AttendanceDAO();

   
    public boolean markPresent(int studentId, int courseId, LocalDate date) {
        int id = attendanceDAO.generateAttendanceId();
        Attendance attendance = new Attendance(id, studentId, courseId, date, "Present");
        return attendanceDAO.markAttendance(attendance);
    }

  
    public boolean markAbsent(int studentId, int courseId, LocalDate date) {
        int id = attendanceDAO.generateAttendanceId();
        Attendance attendance = new Attendance(id, studentId, courseId, date, "Absent");
        return attendanceDAO.markAttendance(attendance);
    }
}
