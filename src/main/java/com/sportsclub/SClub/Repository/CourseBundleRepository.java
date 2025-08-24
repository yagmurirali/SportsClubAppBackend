package com.sportsclub.SClub.Repository;

import com.sportsclub.SClub.CourseBundle;
import com.sportsclub.SClub.User;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseBundleRepository extends JpaRepository<CourseBundle, Long> {
    List<CourseBundle> findByMember(User member);
}
