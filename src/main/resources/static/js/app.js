// PortfolioPro Main JavaScript File

document.addEventListener('DOMContentLoaded', function() {
    // Initialize tooltips
    const tooltipTriggerList = [].slice.call(document.querySelectorAll('[data-bs-toggle="tooltip"]'));
    const tooltipList = tooltipTriggerList.map(function (tooltipTriggerEl) {
        return new bootstrap.Tooltip(tooltipTriggerEl);
    });

    // Form validation enhancements
    const forms = document.querySelectorAll('.needs-validation');
    Array.from(forms).forEach(form => {
        form.addEventListener('submit', event => {
            if (!form.checkValidity()) {
                event.preventDefault();
                event.stopPropagation();
            }
            form.classList.add('was-validated');
        }, false);
    });

    // Auto-dismiss alerts after 5 seconds
    const alerts = document.querySelectorAll('.alert');
    alerts.forEach(alert => {
        setTimeout(() => {
            const bsAlert = new bootstrap.Alert(alert);
            bsAlert.close();
        }, 5000);
    });

    // Password strength indicator
    const passwordInput = document.getElementById('password');
    if (passwordInput) {
        passwordInput.addEventListener('input', function() {
            const strengthIndicator = document.getElementById('password-strength');
            if (strengthIndicator) {
                const strength = calculatePasswordStrength(this.value);
                strengthIndicator.textContent = strength.text;
                strengthIndicator.className = `password-strength ${strength.class}`;
            }
        });
    }

    // Image preview for file inputs
    const imageInputs = document.querySelectorAll('input[type="file"]');
    imageInputs.forEach(input => {
        input.addEventListener('change', function() {
            const preview = document.getElementById(this.id + '-preview');
            if (preview && this.files && this.files[0]) {
                const reader = new FileReader();
                reader.onload = function(e) {
                    preview.src = e.target.result;
                    preview.style.display = 'block';
                };
                reader.readAsDataURL(this.files[0]);
            }
        });
    });

    // Smooth scrolling for anchor links
    document.querySelectorAll('a[href^="#"]').forEach(anchor => {
        anchor.addEventListener('click', function (e) {
            e.preventDefault();
            const target = document.querySelector(this.getAttribute('href'));
            if (target) {
                target.scrollIntoView({
                    behavior: 'smooth',
                    block: 'start'
                });
            }
        });
    });

    // Portfolio section management
    initializePortfolioSections();
});

// Password strength calculator
function calculatePasswordStrength(password) {
    let strength = 0;
    let text = 'Very Weak';
    let className = 'very-weak';

    if (password.length >= 6) strength++;
    if (password.match(/[a-z]+/)) strength++;
    if (password.match(/[A-Z]+/)) strength++;
    if (password.match(/[0-9]+/)) strength++;
    if (password.match(/[!@#$%^&*(),.?":{}|<>]+/)) strength++;

    switch(strength) {
        case 1:
            text = 'Very Weak';
            className = 'very-weak';
            break;
        case 2:
            text = 'Weak';
            className = 'weak';
            break;
        case 3:
            text = 'Medium';
            className = 'medium';
            break;
        case 4:
            text = 'Strong';
            className = 'strong';
            break;
        case 5:
            text = 'Very Strong';
            className = 'very-strong';
            break;
    }

    return { text, class: className };
}

// Portfolio section management
function initializePortfolioSections() {
    // Add experience section
    window.addExperience = function() {
        const experiencesContainer = document.getElementById('experiences-container');
        const experienceTemplate = document.getElementById('experience-template');
        const newExperience = experienceTemplate.content.cloneNode(true);
        experiencesContainer.appendChild(newExperience);
        updateSectionCounts();
    };

    // Add education section
    window.addEducation = function() {
        const educationContainer = document.getElementById('education-container');
        const educationTemplate = document.getElementById('education-template');
        const newEducation = educationTemplate.content.cloneNode(true);
        educationContainer.appendChild(newEducation);
        updateSectionCounts();
    };

    // Add skill section
    window.addSkill = function() {
        const skillsContainer = document.getElementById('skills-container');
        const skillTemplate = document.getElementById('skill-template');
        const newSkill = skillTemplate.content.cloneNode(true);
        skillsContainer.appendChild(newSkill);
        updateSectionCounts();
    };

    // Remove section
    window.removeSection = function(button) {
        const section = button.closest('.portfolio-section');
        section.remove();
        updateSectionCounts();
    };

    // Update section counts
    function updateSectionCounts() {
        const experienceCount = document.querySelectorAll('.experience-section').length;
        const educationCount = document.querySelectorAll('.education-section').length;
        const skillCount = document.querySelectorAll('.skill-section').length;
        
        document.getElementById('experience-count').textContent = experienceCount;
        document.getElementById('education-count').textContent = educationCount;
        document.getElementById('skill-count').textContent = skillCount;
    }

    // Initialize counts
    updateSectionCounts();
}

// Color picker functionality
function initializeColorPickers() {
    const colorInputs = document.querySelectorAll('input[type="color"]');
    colorInputs.forEach(input => {
        input.addEventListener('change', function() {
            const previewElement = document.getElementById(this.dataset.preview);
            if (previewElement) {
                previewElement.style.backgroundColor = this.value;
            }
        });
    });
}

// Real-time portfolio preview
function updatePortfolioPreview() {
    // This would be implemented based on your specific preview requirements
    console.log('Portfolio preview updated');
}

// Export functions for global access
window.PortfolioPro = {
    calculatePasswordStrength,
    initializeColorPickers,
    updatePortfolioPreview
};