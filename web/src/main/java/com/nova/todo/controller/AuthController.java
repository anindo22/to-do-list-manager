package com.nova.todo.controller;

import com.nova.todo.model.User;
import com.nova.todo.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Login, register and logout pages.
 * After login, the user's id and name are kept in the session,
 * so the system remembers who is logged in.
 */
@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // Home page: shows what the app can do, with Log In and
    // Sign Up options. No login is needed to see this page.
    @GetMapping("/")
    public String home(HttpSession session, Model model) {
        model.addAttribute("userName", session.getAttribute("userName"));
        return "home";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {
        User user = userService.login(username.trim(), password);
        if (user == null) {
            model.addAttribute("error", "Wrong username or password.");
            return "login";
        }
        session.setAttribute("userId", user.getId());
        session.setAttribute("userName", user.getName());
        return "redirect:/tasks";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String name,
                           @RequestParam String username,
                           @RequestParam String password,
                           Model model) {
        String error = userService.register(name.trim(), username.trim(), password);
        if (error != null) {
            model.addAttribute("error", error);
            return "register";
        }
        model.addAttribute("message", "Account created. Now log in.");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
