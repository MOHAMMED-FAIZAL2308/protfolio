package com.example.portfolio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Locale;

@Controller
public class HomeController {

    @Autowired
    private UserService userService;

    @Autowired
    private MessageSource messageSource;

    // Home page
    @GetMapping("/")
    public String home() {
        return "home";
    }

    // About page
    @GetMapping("/about")
    public String about() {
        return "about";
    }

    // Education page
    @GetMapping("/education")
    public String education() {
        return "education";
    }

    // Projects page
    @GetMapping("/projects")
    public String projects() {
        return "projects";
    }

    // Greet (i18n)
    @GetMapping("/greet")
    @ResponseBody
    public String greet(Locale locale) {
        return messageSource.getMessage("greeting", null, locale);
    }

    // Show contact form
    @GetMapping("/contact")
    public String showContactForm(Model model) {
        model.addAttribute("user", new User());
        return "contact";
    }

    // Handle contact form submission
    @PostMapping("/contact")
    public String submitContactForm(@ModelAttribute User user, Model model) {
        userService.saveMessage(user);
        model.addAttribute("success", "Message sent successfully!");
        model.addAttribute("user", new User()); // Reset the form
        return "contact";
    }
}
