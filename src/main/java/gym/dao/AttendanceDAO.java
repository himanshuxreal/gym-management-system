package gym.dao;

import gym.model.Attendance;
import java.util.List;

/**
 * DAO interface for Attendance entity.
 * Demonstrates ABSTRACTION — hides database implementation details.
 */
public interface AttendanceDAO {

    /** Mark attendance for a member */
    void addAttendance(Attendance attendance);

    /** Get attendance records for a specific member */
    List<Attendance> getAttendanceByMember(int memberId);

    /** Get all attendance records (with member names via JOIN) */
    List<Attendance> getAllAttendance();

    /** Get attendance count for today */
    int getTodayPresentCount();
}
