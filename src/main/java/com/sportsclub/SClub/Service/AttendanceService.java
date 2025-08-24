package com.sportsclub.SClub.Service;

import com.sportsclub.SClub.Attendance;
import com.sportsclub.SClub.Repository.AttendanceRepository;
import com.sportsclub.SClub.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final UserService userService;

    @Autowired
    public AttendanceService(AttendanceRepository attendanceRepository, UserService userService) {
        this.attendanceRepository = attendanceRepository;
        this.userService = userService;
    }

    public Attendance recordAttendance(User member, LocalDate date) {
        Attendance attendance = new Attendance(member, date);
        userService.decreaseRemainingCourses(member.getUid());
        return attendanceRepository.save(attendance);
    }

    public List<Attendance> getAllByMember(User member) {
        return attendanceRepository.findByMember(member);
    }

    public List<Attendance> getAttendancesByMemberId(Long memberId) {
        return attendanceRepository.findByMemberUid(memberId);
    }
}
