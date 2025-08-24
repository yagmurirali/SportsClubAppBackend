package com.sportsclub.SClub.Controller;

import com.sportsclub.SClub.Attendance;
import com.sportsclub.SClub.CourseBundle;
import com.sportsclub.SClub.User;
import com.sportsclub.SClub.Service.AttendanceService;
import com.sportsclub.SClub.Service.CourseBundleService;
import com.sportsclub.SClub.Service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:3000")
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private CourseBundleService courseBundleService;

    @Autowired
    private AttendanceService attendanceService;

    @GetMapping("/members")
    public List<User> getAllMembers() {
        return userService.getAllMembers();
    }

    @GetMapping("/members/nocourses")
    public List<User> getMembersWithoutCourses() {
        return userService.getMembersWithoutCourses();
    }

    @PostMapping("/sell/{memberId}")
    public CourseBundle sellCourseBundle(@PathVariable Long memberId) {
        User member = userService.getById(memberId).orElseThrow();
        return courseBundleService.sellBundleToMember(member);
    }

    @GetMapping("/api/member/{memberId}/attendances")
    public List<Attendance> getAttendances(@PathVariable Long memberId) {
        return attendanceService.getAttendancesByMemberId(memberId);
    }

}
