package com.sportsclub.SClub;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name="CourseBundle")
public class CourseBundle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cid;

    @Column(name= "total_courses", nullable = false)
    private int totalCourses=10;

    @Column(name = "purchase_date", nullable = false)
    private LocalDate purchaseDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", nullable = false)
    private User member;

    public CourseBundle(User member, int totalCourses, LocalDate purchaseDate) {
        this.member = member;
        this.totalCourses = totalCourses;
        this.purchaseDate = purchaseDate;
    }

    public CourseBundle(){}

    public Long getId() {
        return cid;
    }

    public void setId(Long cid) {
        this.cid = cid;
    }

    public int getTotalCourses() {
        return totalCourses;
    }

    public void setTotalCourses(int totalCourses) {
        this.totalCourses = totalCourses;
    }

    public LocalDate getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(LocalDate purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public User getMember() {
        return member;
    }

    public void setMember(User member) {
        this.member = member;
    }

    @Override
    public String toString() {
        return "CourseBundle{" + "id=" + cid + ", totalCourses=" + totalCourses + ", purchaseDate=" + purchaseDate + '}';
    }
}
