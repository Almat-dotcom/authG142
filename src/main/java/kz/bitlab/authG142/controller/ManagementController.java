package kz.bitlab.authG142.controller;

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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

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
}
