package com.portfoliobuilder.service;

import com.portfoliobuilder.entity.*;
import com.portfoliobuilder.repository.PortfolioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

@Service
public class PortfolioService {

    @Autowired
    private PortfolioRepository portfolioRepository;

    // Create a new portfolio for user
    public Portfolio createPortfolio(Portfolio portfolio, User user) {
        portfolio.setUser(user);
        return portfolioRepository.save(portfolio);
    }

    // Get all portfolios for a specific user
    public List<Portfolio> getUserPortfolios(User user) {
        return portfolioRepository.findByUser(user);
    }

    // Get portfolio by ID and user (security check)
    public Optional<Portfolio> getPortfolioByIdAndUser(Long portfolioId, User user) {
        return portfolioRepository.findByIdAndUser(portfolioId, user);
    }

    // Get public portfolio by ID
    public Optional<Portfolio> getPublicPortfolio(Long portfolioId) {
        Optional<Portfolio> portfolio = portfolioRepository.findById(portfolioId);
        if (portfolio.isPresent() && portfolio.get().getUser().isEnabled()) {
            return portfolio;
        }
        return Optional.empty();
    }

    // Update portfolio basic information
    public Portfolio updatePortfolioBasicInfo(Long portfolioId, Portfolio updatedPortfolio, User user) {
        Optional<Portfolio> existingPortfolio = portfolioRepository.findByIdAndUser(portfolioId, user);
        
        if (existingPortfolio.isPresent()) {
            Portfolio portfolio = existingPortfolio.get();
            portfolio.setTitle(updatedPortfolio.getTitle());
            portfolio.setBio(updatedPortfolio.getBio());
            portfolio.setProfession(updatedPortfolio.getProfession());
            portfolio.setPrimaryColor(updatedPortfolio.getPrimaryColor());
            portfolio.setSecondaryColor(updatedPortfolio.getSecondaryColor());
            portfolio.setFontFamily(updatedPortfolio.getFontFamily());
            
            return portfolioRepository.save(portfolio);
        }
        return null;
    }

    // Handle profile image upload
    public String updateProfileImage(Long portfolioId, MultipartFile profileImage, User user) throws IOException {
        Optional<Portfolio> portfolio = portfolioRepository.findByIdAndUser(portfolioId, user);
        
        if (portfolio.isPresent() && profileImage != null && !profileImage.isEmpty()) {
            String imagePath = saveImageAsBase64(profileImage);
            portfolio.get().setProfileImage(imagePath);
            portfolioRepository.save(portfolio.get());
            return imagePath;
        }
        return null;
    }

    // Handle cover image upload
    public String updateCoverImage(Long portfolioId, MultipartFile coverImage, User user) throws IOException {
        Optional<Portfolio> portfolio = portfolioRepository.findByIdAndUser(portfolioId, user);
        
        if (portfolio.isPresent() && coverImage != null && !coverImage.isEmpty()) {
            String imagePath = saveImageAsBase64(coverImage);
            portfolio.get().setCoverImage(imagePath);
            portfolioRepository.save(portfolio.get());
            return imagePath;
        }
        return null;
    }

    // Add experience to portfolio
    public boolean addExperience(Long portfolioId, Experience experience, User user) {
        Optional<Portfolio> portfolio = portfolioRepository.findByIdAndUser(portfolioId, user);
        
        if (portfolio.isPresent()) {
            experience.setPortfolio(portfolio.get());
            portfolio.get().getExperiences().add(experience);
            portfolioRepository.save(portfolio.get());
            return true;
        }
        return false;
    }

    // Add education to portfolio
    public boolean addEducation(Long portfolioId, Education education, User user) {
        Optional<Portfolio> portfolio = portfolioRepository.findByIdAndUser(portfolioId, user);
        
        if (portfolio.isPresent()) {
            education.setPortfolio(portfolio.get());
            portfolio.get().getEducation().add(education);
            portfolioRepository.save(portfolio.get());
            return true;
        }
        return false;
    }

    // Add skill to portfolio
    public boolean addSkill(Long portfolioId, Skill skill, User user) {
        Optional<Portfolio> portfolio = portfolioRepository.findByIdAndUser(portfolioId, user);
        
        if (portfolio.isPresent()) {
            skill.setPortfolio(portfolio.get());
            portfolio.get().getSkills().add(skill);
            portfolioRepository.save(portfolio.get());
            return true;
        }
        return false;
    }

    // Add project to portfolio
    public boolean addProject(Long portfolioId, Project project, User user) {
        Optional<Portfolio> portfolio = portfolioRepository.findByIdAndUser(portfolioId, user);
        
        if (portfolio.isPresent()) {
            project.setPortfolio(portfolio.get());
            portfolio.get().getProjects().add(project);
            portfolioRepository.save(portfolio.get());
            return true;
        }
        return false;
    }

    // Add social link to portfolio
    public boolean addSocialLink(Long portfolioId, SocialLink socialLink, User user) {
        Optional<Portfolio> portfolio = portfolioRepository.findByIdAndUser(portfolioId, user);
        
        if (portfolio.isPresent()) {
            socialLink.setPortfolio(portfolio.get());
            portfolio.get().getSocialLinks().add(socialLink);
            portfolioRepository.save(portfolio.get());
            return true;
        }
        return false;
    }

    // Remove experience from portfolio
    public boolean removeExperience(Long portfolioId, Long experienceId, User user) {
        Optional<Portfolio> portfolio = portfolioRepository.findByIdAndUser(portfolioId, user);
        
        if (portfolio.isPresent()) {
            boolean removed = portfolio.get().getExperiences().removeIf(exp -> exp.getId().equals(experienceId));
            if (removed) {
                portfolioRepository.save(portfolio.get());
                return true;
            }
        }
        return false;
    }

    // Remove education from portfolio
    public boolean removeEducation(Long portfolioId, Long educationId, User user) {
        Optional<Portfolio> portfolio = portfolioRepository.findByIdAndUser(portfolioId, user);
        
        if (portfolio.isPresent()) {
            boolean removed = portfolio.get().getEducation().removeIf(edu -> edu.getId().equals(educationId));
            if (removed) {
                portfolioRepository.save(portfolio.get());
                return true;
            }
        }
        return false;
    }

    // Remove skill from portfolio
    public boolean removeSkill(Long portfolioId, Long skillId, User user) {
        Optional<Portfolio> portfolio = portfolioRepository.findByIdAndUser(portfolioId, user);
        
        if (portfolio.isPresent()) {
            boolean removed = portfolio.get().getSkills().removeIf(skill -> skill.getId().equals(skillId));
            if (removed) {
                portfolioRepository.save(portfolio.get());
                return true;
            }
        }
        return false;
    }

    // Remove project from portfolio
    public boolean removeProject(Long portfolioId, Long projectId, User user) {
        Optional<Portfolio> portfolio = portfolioRepository.findByIdAndUser(portfolioId, user);
        
        if (portfolio.isPresent()) {
            boolean removed = portfolio.get().getProjects().removeIf(project -> project.getId().equals(projectId));
            if (removed) {
                portfolioRepository.save(portfolio.get());
                return true;
            }
        }
        return false;
    }

    // Remove social link from portfolio
    public boolean removeSocialLink(Long portfolioId, Long socialLinkId, User user) {
        Optional<Portfolio> portfolio = portfolioRepository.findByIdAndUser(portfolioId, user);
        
        if (portfolio.isPresent()) {
            boolean removed = portfolio.get().getSocialLinks().removeIf(link -> link.getId().equals(socialLinkId));
            if (removed) {
                portfolioRepository.save(portfolio.get());
                return true;
            }
        }
        return false;
    }

    // Delete entire portfolio
    public boolean deletePortfolio(Long portfolioId, User user) {
        Optional<Portfolio> portfolio = portfolioRepository.findByIdAndUser(portfolioId, user);
        
        if (portfolio.isPresent()) {
            portfolioRepository.delete(portfolio.get());
            return true;
        }
        return false;
    }

    // Duplicate portfolio (create a copy)
    public Portfolio duplicatePortfolio(Long portfolioId, User user) {
        Optional<Portfolio> originalPortfolio = portfolioRepository.findByIdAndUser(portfolioId, user);
        
        if (originalPortfolio.isPresent()) {
            Portfolio original = originalPortfolio.get();
            Portfolio duplicate = new Portfolio();
            
            // Copy basic information
            duplicate.setTitle(original.getTitle() + " (Copy)");
            duplicate.setBio(original.getBio());
            duplicate.setProfession(original.getProfession());
            duplicate.setProfileImage(original.getProfileImage());
            duplicate.setCoverImage(original.getCoverImage());
            duplicate.setPrimaryColor(original.getPrimaryColor());
            duplicate.setSecondaryColor(original.getSecondaryColor());
            duplicate.setFontFamily(original.getFontFamily());
            duplicate.setUser(user);
            
            // Save the duplicate first to get an ID
            Portfolio savedDuplicate = portfolioRepository.save(duplicate);
            
            // Note: Deep copying of experiences, education, etc. would go here
            // For simplicity, we're only copying basic info
            
            return savedDuplicate;
        }
        return null;
    }

    // Get portfolio statistics
    public PortfolioStatistics getPortfolioStatistics(Long portfolioId, User user) {
        Optional<Portfolio> portfolio = portfolioRepository.findByIdAndUser(portfolioId, user);
        
        if (portfolio.isPresent()) {
            Portfolio portfolioObj = portfolio.get();
            return new PortfolioStatistics(
                portfolioObj.getExperiences().size(),
                portfolioObj.getEducation().size(),
                portfolioObj.getSkills().size(),
                portfolioObj.getProjects().size(),
                portfolioObj.getSocialLinks().size()
            );
        }
        return null;
    }

    // Helper method to save image as Base64
    private String saveImageAsBase64(MultipartFile image) throws IOException {
        if (image.isEmpty()) {
            return null;
        }

        byte[] bytes = image.getBytes();
        String base64Image = Base64.getEncoder().encodeToString(bytes);
        return "data:" + image.getContentType() + ";base64," + base64Image;
    }

    // Statistics inner class
    public static class PortfolioStatistics {
        private int experienceCount;
        private int educationCount;
        private int skillCount;
        private int projectCount;
        private int socialLinkCount;

        public PortfolioStatistics(int experienceCount, int educationCount, int skillCount, int projectCount, int socialLinkCount) {
            this.experienceCount = experienceCount;
            this.educationCount = educationCount;
            this.skillCount = skillCount;
            this.projectCount = projectCount;
            this.socialLinkCount = socialLinkCount;
        }

        // Getters
        public int getExperienceCount() { return experienceCount; }
        public int getEducationCount() { return educationCount; }
        public int getSkillCount() { return skillCount; }
        public int getProjectCount() { return projectCount; }
        public int getSocialLinkCount() { return socialLinkCount; }
        
        public int getTotalSections() {
            return experienceCount + educationCount + skillCount + projectCount + socialLinkCount;
        }
    }
}