package gym.service;

import gym.dao.AttendanceDAO;
import gym.dao.AttendanceDAOImpl;
import gym.model.Attendance;
import java.util.List;

/**
 * Service layer for Attendance operations.
 * Validates attendance data before passing to DAO layer.
 */
public class AttendanceService {

    private final AttendanceDAO attendanceDAO;

    public AttendanceService() {
        this.attendanceDAO = new AttendanceDAOImpl();
    }

    public void markAttendance(Attendance attendance) {
        validateAttendance(attendance);
        attendanceDAO.addAttendance(attendance);
    }

    public List<Attendance> getAttendanceByMember(int memberId) {
        return attendanceDAO.getAttendanceByMember(memberId);
    }

    public List<Attendance> getAllAttendance() {
        return attendanceDAO.getAllAttendance();
    }

    public int getTodayPresentCount() {
        return attendanceDAO.getTodayPresentCount();
    }

    /** Validate attendance data */
    private void validateAttendance(Attendance attendance) {
        if (attendance.getMemberId() <= 0) {
            throw new IllegalArgumentException("Please select a member.");
        }
        if (attendance.getDate() == null || attendance.getDate().trim().isEmpty()) {
            throw new IllegalArgumentException("Please enter a valid date (YYYY-MM-DD).");
        }
        // Validate date format: YYYY-MM-DD
        if (!attendance.getDate().matches("\\d{4}-\\d{2}-\\d{2}")) {
            throw new IllegalArgumentException("Date must be in YYYY-MM-DD format.");
        }
        if (attendance.getStatus() == null ||
            (!attendance.getStatus().equals("Present") && !attendance.getStatus().equals("Absent"))) {
            throw new IllegalArgumentException("Status must be 'Present' or 'Absent'.");
        }
    }
}
