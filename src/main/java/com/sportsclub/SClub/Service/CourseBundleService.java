package com.sportsclub.SClub.Service;

import com.sportsclub.SClub.CourseBundle;
import com.sportsclub.SClub.Repository.CourseBundleRepository;
import com.sportsclub.SClub.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class CourseBundleService {
    private final CourseBundleRepository courseBundleRepository;
    private final UserService userService;

    @Autowired
    public CourseBundleService(CourseBundleRepository courseBundleRepository, UserService userService) {
        this.courseBundleRepository = courseBundleRepository;
        this.userService = userService;
    }

    public CourseBundle sellBundleToMember(User member) {
        int totalCourses = 10;
        CourseBundle bundle = new CourseBundle(member, totalCourses, LocalDate.now());
        userService.increaseRemainingCourses(member.getUid());
        return courseBundleRepository.save(bundle);
    }

}
