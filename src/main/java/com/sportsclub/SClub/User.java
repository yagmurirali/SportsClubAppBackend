package com.sportsclub.SClub;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;


@Entity
@Table(name = "User")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long uid;

    @Column(nullable = false, length = 50)
    private String username;

    @Column(nullable = false, length = 100)
    private String password;

    @Column(length = 100)
    private String email;

    @Column(name = "remaining_courses", nullable = false)
    private int remainingCourses = 0;

    @Column(name = "phone")
    private String phone;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    public enum Role{
        ADMIN, MEMBER
    }
    @OneToMany(mappedBy = "member", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<CourseBundle> courseBundles;

    @OneToMany(mappedBy = "member", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Attendance> attendances;

    public User(String username, String password, String email, int remainingCourses, Role role, String phone) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.remainingCourses = remainingCourses;
        this.role = role;
        this.phone = phone;
    }

    public User(){}

    public Long getUid() {
        return uid;
    }

    public void setUid(Long uid) {
        this.uid = uid;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getRemainingCourses() {
        return remainingCourses;
    }

    public void setRemainingCourses(int remainingCourses) {
        this.remainingCourses = remainingCourses;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public List<CourseBundle> getCourseBundles() {
        return courseBundles;
    }

    public void setCourseBundles(List<CourseBundle> courseBundles) {
        this.courseBundles = courseBundles;
    }

    public List<Attendance> getAttendances() {
        return attendances;
    }

    public void setAttendances(List<Attendance> attendances) {
        this.attendances = attendances;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return "User{" + "uid=" + uid + ", username='" + username + '\'' + ", email='" + email + '\'' + ", remainingCourses=" + remainingCourses + ", role=" + role + '}';
    }
}
