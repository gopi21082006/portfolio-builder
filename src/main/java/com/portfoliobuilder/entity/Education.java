package com.portfoliobuilder.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "education")
public class Education {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String institution;
    
    @Column(nullable = false)
    private String degree;
    
    private String fieldOfStudy;
    
    @Column(name = "start_date")
    private LocalDate startDate;
    
    @Column(name = "end_date")
    private LocalDate endDate;
    
    private boolean current; // If currently studying here
    
    private String grade;
    
    private String location;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    private String achievements;
    
    private String relevantCourses;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "portfolio_id")
    private Portfolio portfolio;
    
    // Constructors
    public Education() {}
    
    public Education(String institution, String degree, String fieldOfStudy) {
        this.institution = institution;
        this.degree = degree;
        this.fieldOfStudy = fieldOfStudy;
    }
    
    public Education(String institution, String degree, String fieldOfStudy, LocalDate startDate, LocalDate endDate) {
        this.institution = institution;
        this.degree = degree;
        this.fieldOfStudy = fieldOfStudy;
        this.startDate = startDate;
        this.endDate = endDate;
    }
    
    // Getters and Setters
    public Long getId() { 
        return id; 
    }
    
    public void setId(Long id) { 
        this.id = id; 
    }
    
    public String getInstitution() { 
        return institution; 
    }
    
    public void setInstitution(String institution) { 
        this.institution = institution; 
    }
    
    public String getDegree() { 
        return degree; 
    }
    
    public void setDegree(String degree) { 
        this.degree = degree; 
    }
    
    public String getFieldOfStudy() { 
        return fieldOfStudy; 
    }
    
    public void setFieldOfStudy(String fieldOfStudy) { 
        this.fieldOfStudy = fieldOfStudy; 
    }
    
    public LocalDate getStartDate() { 
        return startDate; 
    }
    
    public void setStartDate(LocalDate startDate) { 
        this.startDate = startDate; 
    }
    
    public LocalDate getEndDate() { 
        return endDate; 
    }
    
    public void setEndDate(LocalDate endDate) { 
        this.endDate = endDate; 
    }
    
    public boolean isCurrent() { 
        return current; 
    }
    
    public void setCurrent(boolean current) { 
        this.current = current; 
    }
    
    public String getGrade() { 
        return grade; 
    }
    
    public void setGrade(String grade) { 
        this.grade = grade; 
    }
    
    public String getLocation() { 
        return location; 
    }
    
    public void setLocation(String location) { 
        this.location = location; 
    }
    
    public String getDescription() { 
        return description; 
    }
    
    public void setDescription(String description) { 
        this.description = description; 
    }
    
    public String getAchievements() { 
        return achievements; 
    }
    
    public void setAchievements(String achievements) { 
        this.achievements = achievements; 
    }
    
    public String getRelevantCourses() { 
        return relevantCourses; 
    }
    
    public void setRelevantCourses(String relevantCourses) { 
        this.relevantCourses = relevantCourses; 
    }
    
    public Portfolio getPortfolio() { 
        return portfolio; 
    }
    
    public void setPortfolio(Portfolio portfolio) { 
        this.portfolio = portfolio; 
    }
    
    // Utility method to get display date
    public String getDisplayDate() {
        if (current) {
            return startDate.getMonth().toString() + " " + startDate.getYear() + " - Present";
        } else if (startDate != null && endDate != null) {
            return startDate.getMonth().toString() + " " + startDate.getYear() + " - " + 
                   endDate.getMonth().toString() + " " + endDate.getYear();
        } else if (startDate != null) {
            return startDate.getMonth().toString() + " " + startDate.getYear();
        }
        return "Date not specified";
    }
    
    // Utility method to get duration in years/months
    public String getDuration() {
        if (startDate != null && endDate != null) {
            long months = java.time.temporal.ChronoUnit.MONTHS.between(startDate, endDate);
            long years = months / 12;
            long remainingMonths = months % 12;
            
            if (years > 0 && remainingMonths > 0) {
                return years + " yr " + remainingMonths + " mo";
            } else if (years > 0) {
                return years + " yr";
            } else {
                return remainingMonths + " mo";
            }
        } else if (current && startDate != null) {
            long months = java.time.temporal.ChronoUnit.MONTHS.between(startDate, LocalDate.now());
            long years = months / 12;
            long remainingMonths = months % 12;
            
            if (years > 0 && remainingMonths > 0) {
                return years + " yr " + remainingMonths + " mo (ongoing)";
            } else if (years > 0) {
                return years + " yr (ongoing)";
            } else {
                return remainingMonths + " mo (ongoing)";
            }
        }
        return "Duration not specified";
    }
    
    @Override
    public String toString() {
        return "Education{" +
                "id=" + id +
                ", institution='" + institution + '\'' +
                ", degree='" + degree + '\'' +
                ", fieldOfStudy='" + fieldOfStudy + '\'' +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", current=" + current +
                '}';
    }
}