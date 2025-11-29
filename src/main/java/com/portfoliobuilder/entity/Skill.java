package com.portfoliobuilder.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "skills")
public class Skill {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    private String category; // Technical, Soft Skills, Languages, Tools, etc.
    
    private Integer proficiency; // 1-100 percentage
    
    private Integer yearsOfExperience;
    
    private String icon; // Font awesome icon class or custom icon
    
    private String color; // Custom color for display
    
    private Integer sortOrder; // For ordering skills
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "portfolio_id")
    private Portfolio portfolio;
    
    // Constructors
    public Skill() {}
    
    public Skill(String name, String category) {
        this.name = name;
        this.category = category;
    }
    
    public Skill(String name, String category, Integer proficiency) {
        this.name = name;
        this.category = category;
        this.proficiency = proficiency;
    }
    
    // Getters and Setters
    public Long getId() { 
        return id; 
    }
    
    public void setId(Long id) { 
        this.id = id; 
    }
    
    public String getName() { 
        return name; 
    }
    
    public void setName(String name) { 
        this.name = name; 
    }
    
    public String getCategory() { 
        return category; 
    }
    
    public void setCategory(String category) { 
        this.category = category; 
    }
    
    public Integer getProficiency() { 
        return proficiency; 
    }
    
    public void setProficiency(Integer proficiency) { 
        this.proficiency = proficiency; 
    }
    
    public Integer getYearsOfExperience() { 
        return yearsOfExperience; 
    }
    
    public void setYearsOfExperience(Integer yearsOfExperience) { 
        this.yearsOfExperience = yearsOfExperience; 
    }
    
    public String getIcon() { 
        return icon; 
    }
    
    public void setIcon(String icon) { 
        this.icon = icon; 
    }
    
    public String getColor() { 
        return color; 
    }
    
    public void setColor(String color) { 
        this.color = color; 
    }
    
    public Integer getSortOrder() { 
        return sortOrder; 
    }
    
    public void setSortOrder(Integer sortOrder) { 
        this.sortOrder = sortOrder; 
    }
    
    public Portfolio getPortfolio() { 
        return portfolio; 
    }
    
    public void setPortfolio(Portfolio portfolio) { 
        this.portfolio = portfolio; 
    }
    
    // Utility methods
    public String getProficiencyLevel() {
        if (proficiency == null) return "Beginner";
        if (proficiency >= 90) return "Expert";
        if (proficiency >= 75) return "Advanced";
        if (proficiency >= 60) return "Intermediate";
        if (proficiency >= 40) return "Beginner+";
        return "Beginner";
    }
    
    public String getProficiencyColor() {
        if (proficiency == null) return "#6c757d";
        if (proficiency >= 90) return "#28a745"; // Green
        if (proficiency >= 75) return "#17a2b8"; // Blue
        if (proficiency >= 60) return "#ffc107"; // Yellow
        if (proficiency >= 40) return "#fd7e14"; // Orange
        return "#dc3545"; // Red
    }
    
    public boolean isTechnicalSkill() {
        return "Technical".equalsIgnoreCase(category) || 
               "Programming".equalsIgnoreCase(category) ||
               "Tools".equalsIgnoreCase(category);
    }
    
    public boolean isSoftSkill() {
        return "Soft Skills".equalsIgnoreCase(category) || 
               "Communication".equalsIgnoreCase(category) ||
               "Leadership".equalsIgnoreCase(category);
    }
    
    public boolean isLanguage() {
        return "Languages".equalsIgnoreCase(category);
    }
    
    @Override
    public String toString() {
        return "Skill{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", proficiency=" + proficiency +
                '}';
    }
}