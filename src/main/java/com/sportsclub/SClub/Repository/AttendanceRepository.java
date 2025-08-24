package com.sportsclub.SClub.Repository;
import com.sportsclub.SClub.Attendance;
import com.sportsclub.SClub.User;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance,Long> {
    List<Attendance> findByMember(User member);

    List<Attendance> findByMemberUid(Long uid);

}
