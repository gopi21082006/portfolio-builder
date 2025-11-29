package com.portfoliobuilder.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "experiences")
public class Experience {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String company;
    
    @Column(nullable = false)
    private String position;
    
    private String employmentType; // Full-time, Part-time, Contract, Internship
    
    private String location;
    
    @Column(name = "start_date")
    private LocalDate startDate;
    
    @Column(name = "end_date")
    private LocalDate endDate;
    
    private boolean current; // If currently working here
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    private String technologies;
    
    private String achievements;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "portfolio_id")
    private Portfolio portfolio;
    
    // Constructors
    public Experience() {}
    
    public Experience(String company, String position) {
        this.company = company;
        this.position = position;
    }
    
    public Experience(String company, String position, LocalDate startDate, LocalDate endDate) {
        this.company = company;
        this.position = position;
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
    
    public String getCompany() { 
        return company; 
    }
    
    public void setCompany(String company) { 
        this.company = company; 
    }
    
    public String getPosition() { 
        return position; 
    }
    
    public void setPosition(String position) { 
        this.position = position; 
    }
    
    public String getEmploymentType() { 
        return employmentType; 
    }
    
    public void setEmploymentType(String employmentType) { 
        this.employmentType = employmentType; 
    }
    
    public String getLocation() { 
        return location; 
    }
    
    public void setLocation(String location) { 
        this.location = location; 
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
    
    public String getDescription() { 
        return description; 
    }
    
    public void setDescription(String description) { 
        this.description = description; 
    }
    
    public String getTechnologies() { 
        return technologies; 
    }
    
    public void setTechnologies(String technologies) { 
        this.technologies = technologies; 
    }
    
    public String getAchievements() { 
        return achievements; 
    }
    
    public void setAchievements(String achievements) { 
        this.achievements = achievements; 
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
        return "Experience{" +
                "id=" + id +
                ", company='" + company + '\'' +
                ", position='" + position + '\'' +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", current=" + current +
                '}';
    }
}