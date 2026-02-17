package kz.bitlab.authG142.controller;

import kz.bitlab.authG142.dto.RegistrRequestDTO;
import kz.bitlab.authG142.model.Permission;
import kz.bitlab.authG142.model.Post;
import kz.bitlab.authG142.model.User;
import kz.bitlab.authG142.repository.UserRepository;
import kz.bitlab.authG142.service.PermissionService;
import kz.bitlab.authG142.service.PostService;
import kz.bitlab.authG142.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.management.relation.Role;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class ManagementController {
    private final UserService userService;
    private final PostService postService;
    private final PermissionService permissionService;
    private final UserRepository userRepository;

    @GetMapping("/posts")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public String postsPage(Model model) {
        model.addAttribute("posts", postService.getAllServices());
        return "posts";
    }

    @GetMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    public String usersPage(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "users";
    }

    @PostMapping("/add-post")
    public String addPost(@RequestParam(name = "name") String name,
                          @RequestParam(name = "content") String content) {
        postService.addPost(name, content);
        return "redirect:/posts";

    }

    @GetMapping("/user-view/{id}")
    public String view(@PathVariable(name = "id") Long id,
                       Model model) {
        User user = userService.getUser(id);
        model.addAttribute("user", user);
        List<Permission> avai = permissionService.getAll();
        avai.removeAll(user.getPermissions());
        model.addAttribute("availableRoles", avai);
        return "userView";
    }

    @PostMapping("/delete-role")
    public String deleteRole(@RequestParam(name = "role_id") Long roleId,
                             @RequestParam(name = "user_id") Long userId) {
        User u = userService.getUser(userId);
        Permission p = permissionService.getById(roleId);
        u.getPermissions().remove(p);
        userRepository.save(u);
        return "redirect:/users";
    }

    @PostMapping("/assign-role")
    public String assignRole(@RequestParam(name = "role_id") Long roleId,
                             @RequestParam(name = "user_id") Long userId) {
        User u = userService.getUser(userId);
        Permission p = permissionService.getById(roleId);
        u.getPermissions().add(p);
        userRepository.save(u);
        return "redirect:/users";
    }

    @PostMapping("/registration")
    public String registr(@RequestParam(name = "user_email") String email,
                          @RequestParam(name = "user_password") String password,
                          @RequestParam(name = "user_repeat_password") String rePassword,
                          @RequestParam(name = "user_full_name") String fullName) {
        Boolean res = userService.signUp(email, password, rePassword, fullName);
        if (res == null) {
            return "redirect:/sign-up?emailError";
        }
        if (res) {
            return "redirect:/sign-up?success";
        } else {
            return "redirect:/sign-up?passwordError";
        }
    }

    @PostMapping("/update-password")
    public String registr(@RequestParam(name = "user_old_password") String oldPass,
                          @RequestParam(name = "user_new_password") String newPass,
                          @RequestParam(name = "user_repeat_new_password") String reNewPass) {
        Boolean res = userService.updatePassword(oldPass, newPass, reNewPass);
        if (res == null) {
            return "redirect:/change-password?oldPasswordError";
        }
        if (res) {
            return "redirect:/change-password?success";
        } else {
            return "redirect:/change-password?newPasswordError";
        }
    }
}
