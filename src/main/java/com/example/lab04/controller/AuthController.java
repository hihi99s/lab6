package com.example.lab04.controller;

import com.example.lab04.model.User;
import com.example.lab04.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String showRegisterForm() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String password,
                           @RequestParam(defaultValue = "USER") String role,
                           Model model) {

        // Kiểm tra username đã tồn tại chưa
        if (userRepository.existsByUsername(username)) {
            model.addAttribute("error", "Tên đăng nhập đã tồn tại!");
            return "register";
        }

        // Kiểm tra mật khẩu
        if (password.length() < 4) {
            model.addAttribute("error", "Mật khẩu phải có ít nhất 4 ký tự!");
            return "register";
        }

        User user = new User(username, passwordEncoder.encode(password), role);
        userRepository.save(user);

        return "redirect:/login?registered=true";
    }
}
