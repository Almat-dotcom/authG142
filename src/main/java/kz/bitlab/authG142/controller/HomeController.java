package kz.bitlab.authG142.controller;

import kz.bitlab.authG142.dto.RegistrRequestDTO;
import kz.bitlab.authG142.model.Post;
import kz.bitlab.authG142.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDateTime;

@Controller
public class HomeController {

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/sign-in")
    public String loginPage(Model model) {
        return "sign-in";
    }

    @GetMapping("/profile")
    public String profile(Model model) {
        return "profile";
    }

    @GetMapping("/sign-up")
    public String signup(Model model) {
        return "sign-up";
    }

    @GetMapping("/change-password")
    public String changePassword(Model model) {
        return "change-password";
    }
}
