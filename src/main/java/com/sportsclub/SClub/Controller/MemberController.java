package com.sportsclub.SClub.Controller;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.sportsclub.SClub.Attendance;
import com.sportsclub.SClub.CourseBundle;
import com.sportsclub.SClub.Service.AttendanceService;
import com.sportsclub.SClub.Service.CourseBundleService;
import com.sportsclub.SClub.Service.UserService;
import com.sportsclub.SClub.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/member")
@CrossOrigin(origins = "http://localhost:3000")
public class MemberController {
    @Autowired
    private UserService userService;

    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private CourseBundleService courseBundleService;


    @GetMapping("/username/{username}/id")
    public ResponseEntity<Long> getMemberIdByUsername(@PathVariable String username) {
        return userService.getUserByUsername(username)
                .map(user -> ResponseEntity.ok(user.getUid()))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/remaining")
    public ResponseEntity<Integer> getRemainingCourses(@PathVariable Long id) {
        return userService.getById(id)
                .map(user -> ResponseEntity.ok(user.getRemainingCourses()))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/attendances")
    public List<Attendance> getAttendances(@PathVariable Long id) {
        User member = userService.getById(id).orElseThrow();
        return attendanceService.getAllByMember(member);
    }

    @PostMapping("/{memberId}/buy")
    public CourseBundle memberBuysBundle(@PathVariable Long memberId) {
        User member = userService.getById(memberId).orElseThrow();
        return courseBundleService.sellBundleToMember(member);
    }

    @PostMapping("/{memberId}/attendance")
    public Attendance recordAttendanceAsMember(@PathVariable Long memberId, @RequestBody Map<String, String> payload){
        User member = userService.getById(memberId).orElseThrow();
        LocalDate date = LocalDate.parse(payload.get("date"));
        return attendanceService.recordAttendance(member, date);
    }

    @GetMapping("/username/{username}/details")
    public Optional<User> getUserDetailsByUsername(@PathVariable String username) {
        return userService.getUserByUsername(username);
    }

    @JsonIgnore
    private String password;


}
