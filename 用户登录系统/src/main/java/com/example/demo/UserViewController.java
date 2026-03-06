package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/users") // <- 保持这个前缀，用于网页访问
public class UserViewController {

    private final UserRepository userRepository;

    public UserViewController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/list")  // <- 改这里，让网页访问路径是 /users/list
    public String showUserList(Model model) {
        model.addAttribute("users", userRepository.findAll());
        return "index"; // index.html
    }
}
