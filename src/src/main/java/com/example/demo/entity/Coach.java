package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "coach")
public class Coach {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "coach_name", nullable = false)
    private String coachName;

    @Column(name = "experience_years", nullable = false)
    private int experienceYears;

    @Column(name = "club_id")
    private Integer clubId; // внешний ключ на sports_club.id

    public Coach() {}

    public Coach(String coachName, int experienceYears, Integer clubId) {
        this.coachName = coachName;
        this.experienceYears = experienceYears;
        this.clubId = clubId;
    }

    // --- геттеры и сеттеры ---
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getCoachName() { return coachName; }
    public void setCoachName(String coachName) { this.coachName = coachName; }

    public int getExperienceYears() { return experienceYears; }
    public void setExperienceYears(int experienceYears) { this.experienceYears = experienceYears; }

    public Integer getClubId() { return clubId; }
    public void setClubId(Integer clubId) { this.clubId = clubId; }
}

