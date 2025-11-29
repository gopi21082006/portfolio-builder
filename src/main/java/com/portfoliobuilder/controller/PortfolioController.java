package com.portfoliobuilder.controller;

import com.portfoliobuilder.entity.*;
import com.portfoliobuilder.repository.PortfolioRepository;
import com.portfoliobuilder.repository.UserRepository;
import com.portfoliobuilder.service.PortfolioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/portfolio")
public class PortfolioController {

    @Autowired
    private PortfolioRepository portfolioRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PortfolioService portfolioService;

    // Portfolio Dashboard - List all user portfolios
    @GetMapping("/dashboard")
    public String showDashboard(Model model, Authentication authentication) {
        String email = authentication.getName();
        User user = userRepository.findByEmail(email).orElseThrow();
        List<Portfolio> portfolios = portfolioRepository.findByUser(user);
        
        model.addAttribute("portfolios", portfolios);
        model.addAttribute("user", user);
        return "dashboard";
    }

    // Show portfolio creation form
    @GetMapping("/create")
    public String showCreateForm(Model model, Authentication authentication) {
        String email = authentication.getName();
        User user = userRepository.findByEmail(email).orElseThrow();
        
        Portfolio portfolio = new Portfolio();
        portfolio.setUser(user);
        portfolio.setTitle(user.getName() + "'s Portfolio");
        
        model.addAttribute("portfolio", portfolio);
        model.addAttribute("user", user);
        return "portfolio-create";
    }

    // Create new portfolio
    @PostMapping("/create")
    public String createPortfolio(@ModelAttribute Portfolio portfolio,
                                 @RequestParam(value = "profileImage", required = false) MultipartFile profileImage,
                                 @RequestParam(value = "coverImage", required = false) MultipartFile coverImage,
                                 Authentication authentication,
                                 RedirectAttributes redirectAttributes) {
        try {
            String email = authentication.getName();
            User user = userRepository.findByEmail(email).orElseThrow();
            portfolio.setUser(user);

            // Handle image uploads
            if (profileImage != null && !profileImage.isEmpty()) {
                String profileImagePath = saveImage(profileImage);
                portfolio.setProfileImage(profileImagePath);
            }

            if (coverImage != null && !coverImage.isEmpty()) {
                String coverImagePath = saveImage(coverImage);
                portfolio.setCoverImage(coverImagePath);
            }

            Portfolio savedPortfolio = portfolioRepository.save(portfolio);
            redirectAttributes.addFlashAttribute("success", "Portfolio created successfully!");
            return "redirect:/portfolio/edit/" + savedPortfolio.getId();

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to create portfolio: " + e.getMessage());
            return "redirect:/portfolio/create";
        }
    }

    // Show portfolio edit form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, Authentication authentication) {
        String email = authentication.getName();
        User user = userRepository.findByEmail(email).orElseThrow();
        Optional<Portfolio> portfolio = portfolioRepository.findByIdAndUser(id, user);

        if (portfolio.isPresent()) {
            model.addAttribute("portfolio", portfolio.get());
            model.addAttribute("user", user);
            
            // Add empty objects for forms
            model.addAttribute("newExperience", new Experience());
            model.addAttribute("newEducation", new Education());
            model.addAttribute("newSkill", new Skill());
            model.addAttribute("newSkill", new Skill());  // Capital 'S'
            model.addAttribute("newSocialLink", new SocialLink());  // Capital 'S'
            
            return "portfolio-edit";
        }
        
        
    // Update portfolio basic info
    @PostMapping("/update/{id}")
    public String updatePortfolio(@PathVariable Long id,
                                 @ModelAttribute Portfolio portfolio,
                                 @RequestParam(value = "profileImage", required = false) MultipartFile profileImage,
                                 @RequestParam(value = "coverImage", required = false) MultipartFile coverImage,
                                 Authentication authentication,
                                 RedirectAttributes redirectAttributes) {
        try {
            String email = authentication.getName();
            User user = userRepository.findByEmail(email).orElseThrow();
            Optional<Portfolio> existingPortfolio = portfolioRepository.findByIdAndUser(id, user);

            if (existingPortfolio.isPresent()) {
                Portfolio updatedPortfolio = existingPortfolio.get();
                updatedPortfolio.setTitle(portfolio.getTitle());
                updatedPortfolio.setBio(portfolio.getBio());
                updatedPortfolio.setProfession(portfolio.getProfession());
                updatedPortfolio.setPrimaryColor(portfolio.getPrimaryColor());
                updatedPortfolio.setSecondaryColor(portfolio.getSecondaryColor());
                updatedPortfolio.setFontFamily(portfolio.getFontFamily());

                // Handle image updates
                if (profileImage != null && !profileImage.isEmpty()) {
                    String profileImagePath = saveImage(profileImage);
                    updatedPortfolio.setProfileImage(profileImagePath);
                }

                if (coverImage != null && !coverImage.isEmpty()) {
                    String coverImagePath = saveImage(coverImage);
                    updatedPortfolio.setCoverImage(coverImagePath);
                }

                portfolioRepository.save(updatedPortfolio);
                redirectAttributes.addFlashAttribute("success", "Portfolio updated successfully!");
            }

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to update portfolio: " + e.getMessage());
        }
        
        return "redirect:/portfolio/edit/" + id;
    }

    // Add experience to portfolio
    @PostMapping("/{portfolioId}/add-experience")
    public String addExperience(@PathVariable Long portfolioId,
                               @ModelAttribute Experience experience,
                               Authentication authentication,
                               RedirectAttributes redirectAttributes) {
        try {
            String email = authentication.getName();
            User user = userRepository.findByEmail(email).orElseThrow();
            Optional<Portfolio> portfolio = portfolioRepository.findByIdAndUser(portfolioId, user);

            if (portfolio.isPresent()) {
                experience.setPortfolio(portfolio.get());
                portfolio.get().getExperiences().add(experience);
                portfolioRepository.save(portfolio.get());
                redirectAttributes.addFlashAttribute("success", "Experience added successfully!");
            }

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to add experience: " + e.getMessage());
        }
        
        return "redirect:/portfolio/edit/" + portfolioId + "#experiences";
    }

    // Add education to portfolio
    @PostMapping("/{portfolioId}/add-education")
    public String addEducation(@PathVariable Long portfolioId,
                              @ModelAttribute Education education,
                              Authentication authentication,
                              RedirectAttributes redirectAttributes) {
        try {
            String email = authentication.getName();
            User user = userRepository.findByEmail(email).orElseThrow();
            Optional<Portfolio> portfolio = portfolioRepository.findByIdAndUser(portfolioId, user);

            if (portfolio.isPresent()) {
                education.setPortfolio(portfolio.get());
                portfolio.get().getEducation().add(education);
                portfolioRepository.save(portfolio.get());
                redirectAttributes.addFlashAttribute("success", "Education added successfully!");
            }

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to add education: " + e.getMessage());
        }
        
        return "redirect:/portfolio/edit/" + portfolioId + "#education";
    }

    // Add skill to portfolio
    @PostMapping("/{portfolioId}/add-skill")
    public String addSkill(@PathVariable Long portfolioId,
                          @ModelAttribute Skill skill,
                          Authentication authentication,
                          RedirectAttributes redirectAttributes) {
        try {
            String email = authentication.getName();
            User user = userRepository.findByEmail(email).orElseThrow();
            Optional<Portfolio> portfolio = portfolioRepository.findByIdAndUser(portfolioId, user);

            if (portfolio.isPresent()) {
                skill.setPortfolio(portfolio.get());
                portfolio.get().getSkills().add(skill);
                portfolioRepository.save(portfolio.get());
                redirectAttributes.addFlashAttribute("success", "Skill added successfully!");
            }

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to add skill: " + e.getMessage());
        }
        
        return "redirect:/portfolio/edit/" + portfolioId + "#skills";
    }

    // Add project to portfolio
    @PostMapping("/{portfolioId}/add-project")
    public String addProject(@PathVariable Long portfolioId,
                            @ModelAttribute Project project,
                            Authentication authentication,
                            RedirectAttributes redirectAttributes) {
        try {
            String email = authentication.getName();
            User user = userRepository.findByEmail(email).orElseThrow();
            Optional<Portfolio> portfolio = portfolioRepository.findByIdAndUser(portfolioId, user);

            if (portfolio.isPresent()) {
                project.setPortfolio(portfolio.get());
                portfolio.get().getProjects().add(project);
                portfolioRepository.save(portfolio.get());
                redirectAttributes.addFlashAttribute("success", "Project added successfully!");
            }

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to add project: " + e.getMessage());
        }
        
        return "redirect:/portfolio/edit/" + portfolioId + "#projects";
    }

    // Add social link to portfolio
    @PostMapping("/{portfolioId}/add-social")
    public String addSocialLink(@PathVariable Long portfolioId,
                               @ModelAttribute SocialLink socialLink,
                               Authentication authentication,
                               RedirectAttributes redirectAttributes) {
        try {
            String email = authentication.getName();
            User user = userRepository.findByEmail(email).orElseThrow();
            Optional<Portfolio> portfolio = portfolioRepository.findByIdAndUser(portfolioId, user);

            if (portfolio.isPresent()) {
                socialLink.setPortfolio(portfolio.get());
                portfolio.get().getSocialLinks().add(socialLink);
                portfolioRepository.save(portfolio.get());
                redirectAttributes.addFlashAttribute("success", "Social link added successfully!");
            }

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to add social link: " + e.getMessage());
        }
        
        return "redirect:/portfolio/edit/" + portfolioId + "#social";
    }

    // Delete portfolio
    @PostMapping("/delete/{id}")
    public String deletePortfolio(@PathVariable Long id,
                                 Authentication authentication,
                                 RedirectAttributes redirectAttributes) {
        try {
            String email = authentication.getName();
            User user = userRepository.findByEmail(email).orElseThrow();
            Optional<Portfolio> portfolio = portfolioRepository.findByIdAndUser(id, user);

            if (portfolio.isPresent()) {
                portfolioRepository.delete(portfolio.get());
                redirectAttributes.addFlashAttribute("success", "Portfolio deleted successfully!");
            }

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to delete portfolio: " + e.getMessage());
        }
        
        return "redirect:/portfolio/dashboard";
    }

    // View public portfolio
    @GetMapping("/view/{id}")
    public String viewPortfolio(@PathVariable Long id, Model model) {
        Optional<Portfolio> portfolio = portfolioRepository.findById(id);
        if (portfolio.isPresent() && portfolio.get().getUser().isEnabled()) {
            model.addAttribute("portfolio", portfolio.get());
            return "portfolio-view";
        }
        return "redirect:/";
    }

    // Helper method to save images
    private String saveImage(MultipartFile image) throws IOException {
        if (image.isEmpty()) {
            return null;
        }

        // For simplicity, storing as base64 in database
        // In production, save to file system or cloud storage
        byte[] bytes = image.getBytes();
        String base64Image = Base64.getEncoder().encodeToString(bytes);
        return "data:" + image.getContentType() + ";base64," + base64Image;
    }

    // Remove experience
    @PostMapping("/{portfolioId}/remove-experience/{experienceId}")
    public String removeExperience(@PathVariable Long portfolioId,
                                  @PathVariable Long experienceId,
                                  Authentication authentication,
                                  RedirectAttributes redirectAttributes) {
        try {
            String email = authentication.getName();
            User user = userRepository.findByEmail(email).orElseThrow();
            Optional<Portfolio> portfolio = portfolioRepository.findByIdAndUser(portfolioId, user);

            if (portfolio.isPresent()) {
                portfolio.get().getExperiences().removeIf(exp -> exp.getId().equals(experienceId));
                portfolioRepository.save(portfolio.get());
                redirectAttributes.addFlashAttribute("success", "Experience removed successfully!");
            }

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to remove experience: " + e.getMessage());
        }
        
        return "redirect:/portfolio/edit/" + portfolioId + "#experiences";
    }

    // Remove education
    @PostMapping("/{portfolioId}/remove-education/{educationId}")
    public String removeEducation(@PathVariable Long portfolioId,
                                 @PathVariable Long educationId,
                                 Authentication authentication,
                                 RedirectAttributes redirectAttributes) {
        try {
            String email = authentication.getName();
            User user = userRepository.findByEmail(email).orElseThrow();
            Optional<Portfolio> portfolio = portfolioRepository.findByIdAndUser(portfolioId, user);

            if (portfolio.isPresent()) {
                portfolio.get().getEducation().removeIf(edu -> edu.getId().equals(educationId));
                portfolioRepository.save(portfolio.get());
                redirectAttributes.addFlashAttribute("success", "Education removed successfully!");
            }

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to remove education: " + e.getMessage());
        }
        
        return "redirect:/portfolio/edit/" + portfolioId + "#education";
    }
}