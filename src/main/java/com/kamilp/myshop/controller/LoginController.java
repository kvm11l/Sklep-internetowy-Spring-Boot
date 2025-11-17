package com.kamilp.myshop.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    private static final Logger logger = LoggerFactory.getLogger(LoginController.class);

    @GetMapping("/login")
    public String loginPage(Model model,
                            @RequestParam(value = "error", required = false) String error,
                            @RequestParam(value = "logout", required = false) String logout,
                            @RequestParam(value = "disabled", required = false) String disabled) {

        if (error != null) {
            model.addAttribute("errorMessage", "Błędna nazwa użytkownika lub hasło. Spróbuj ponownie.");
        }
        if (logout != null) {
            model.addAttribute("message", "Zostałeś pomyślnie wylogowany.");
        }
        if (disabled != null) {
            model.addAttribute("errorMessage", "Twoje konto jest tymczasowo zablokowane.");
        }

        return "login";
    }

    @GetMapping("/default")
    public String defaultAfterLogin() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth != null && auth.isAuthenticated() && auth.getAuthorities() != null) {
            String role = auth.getAuthorities().iterator().next().getAuthority();
            logger.info("User {} logged in with role: {}", auth.getName(), role);

            if ("ROLE_ADMIN".equals(role)) {
                return "redirect:/admin";
            } else if ("ROLE_USER".equals(role)) {
                return "redirect:/user";
            }
        }

        return "redirect:/";
    }

    @GetMapping("/user")
    public String userPage(Authentication auth) {
        if (auth == null || !auth.isAuthenticated()) {
            return "redirect:/login";
        }
        return "user";
    }
}