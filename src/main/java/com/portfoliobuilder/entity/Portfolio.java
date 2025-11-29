package com.portfoliobuilder.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "portfolios")
public class Portfolio {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String title;
    
    @Column(columnDefinition = "TEXT")
    private String bio;
    
    private String profession;
    
    private String profileImage;
    
    private String coverImage;
    
    private String primaryColor = "#3498db";
    
    private String secondaryColor = "#2c3e50";
    
    private String fontFamily = "Arial, sans-serif";
    
    private String template = "modern";
    
    private boolean published = false;
    
    private String customUrl;
    
    private int viewCount = 0;
    
    // Relationships
    @OneToMany(mappedBy = "portfolio", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Experience> experiences = new ArrayList<>();
    
    @OneToMany(mappedBy = "portfolio", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Education> education = new ArrayList<>();
    
    @OneToMany(mappedBy = "portfolio", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Skill> skills = new ArrayList<>();
    
    @OneToMany(mappedBy = "portfolio", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Project> projects = new ArrayList<>();
    
    @OneToMany(mappedBy = "portfolio", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<SocialLink> socialLinks = new ArrayList<>();
    
    @OneToMany(mappedBy = "portfolio", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ContactInfo> contactInfo = new ArrayList<>();
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
    
    // Constructors
    public Portfolio() {}
    
    public Portfolio(String title, User user) {
        this.title = title;
        this.user = user;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    // Lifecycle callbacks
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getId() { 
        return id; 
    }
    
    public void setId(Long id) { 
        this.id = id; 
    }
    
    public String getTitle() { 
        return title; 
    }
    
    public void setTitle(String title) { 
        this.title = title; 
    }
    
    public String getBio() { 
        return bio; 
    }
    
    public void setBio(String bio) { 
        this.bio = bio; 
    }
    
    public String getProfession() { 
        return profession; 
    }
    
    public void setProfession(String profession) { 
        this.profession = profession; 
    }
    
    public String getProfileImage() { 
        return profileImage; 
    }
    
    public void setProfileImage(String profileImage) { 
        this.profileImage = profileImage; 
    }
    
    public String getCoverImage() { 
        return coverImage; 
    }
    
    public void setCoverImage(String coverImage) { 
        this.coverImage = coverImage; 
    }
    
    public String getPrimaryColor() { 
        return primaryColor; 
    }
    
    public void setPrimaryColor(String primaryColor) { 
        this.primaryColor = primaryColor; 
    }
    
    public String getSecondaryColor() { 
        return secondaryColor; 
    }
    
    public void setSecondaryColor(String secondaryColor) { 
        this.secondaryColor = secondaryColor; 
    }
    
    public String getFontFamily() { 
        return fontFamily; 
    }
    
    public void setFontFamily(String fontFamily) { 
        this.fontFamily = fontFamily; 
    }
    
    public String getTemplate() { 
        return template; 
    }
    
    public void setTemplate(String template) { 
        this.template = template; 
    }
    
    public boolean isPublished() { 
        return published; 
    }
    
    public void setPublished(boolean published) { 
        this.published = published; 
    }
    
    public String getCustomUrl() { 
        return customUrl; 
    }
    
    public void setCustomUrl(String customUrl) { 
        this.customUrl = customUrl; 
    }
    
    public int getViewCount() { 
        return viewCount; 
    }
    
    public void setViewCount(int viewCount) { 
        this.viewCount = viewCount; 
    }
    
    public List<Experience> getExperiences() { 
        return experiences; 
    }
    
    public void setExperiences(List<Experience> experiences) { 
        this.experiences = experiences; 
    }
    
    public List<Education> getEducation() { 
        return education; 
    }
    
    public void setEducation(List<Education> education) { 
        this.education = education; 
    }
    
    public List<Skill> getSkills() { 
        return skills; 
    }
    
    public void setSkills(List<Skill> skills) { 
        this.skills = skills; 
    }
    
    public List<Project> getProjects() { 
        return projects; 
    }
    
    public void setProjects(List<Project> projects) { 
        this.projects = projects; 
    }
    
    public List<SocialLink> getSocialLinks() { 
        return socialLinks; 
    }
    
    public void setSocialLinks(List<SocialLink> socialLinks) { 
        this.socialLinks = socialLinks; 
    }
    
    public List<ContactInfo> getContactInfo() { 
        return contactInfo; 
    }
    
    public void setContactInfo(List<ContactInfo> contactInfo) { 
        this.contactInfo = contactInfo; 
    }
    
    public User getUser() { 
        return user; 
    }
    
    public void setUser(User user) { 
        this.user = user; 
    }
    
    public LocalDateTime getCreatedAt() { 
        return createdAt; 
    }
    
    public void setCreatedAt(LocalDateTime createdAt) { 
        this.createdAt = createdAt; 
    }
    
    public LocalDateTime getUpdatedAt() { 
        return updatedAt; 
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) { 
        this.updatedAt = updatedAt; 
    }
    
    // Utility methods
    public void incrementViewCount() {
        this.viewCount++;
    }
    
    public int getTotalSections() {
        int count = 0;
        if (experiences != null && !experiences.isEmpty()) count++;
        if (education != null && !education.isEmpty()) count++;
        if (skills != null && !skills.isEmpty()) count++;
        if (projects != null && !projects.isEmpty()) count++;
        if (socialLinks != null && !socialLinks.isEmpty()) count++;
        if (contactInfo != null && !contactInfo.isEmpty()) count++;
        return count;
    }
    
    public boolean hasContent() {
        return (bio != null && !bio.trim().isEmpty()) ||
               (experiences != null && !experiences.isEmpty()) ||
               (education != null && !education.isEmpty()) ||
               (skills != null && !skills.isEmpty()) ||
               (projects != null && !projects.isEmpty());
    }
    
    @Override
    public String toString() {
        return "Portfolio{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", profession='" + profession + '\'' +
                ", published=" + published +
                '}';
    }
}