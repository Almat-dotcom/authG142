package kz.bitlab.authG142.service.impl;

import kz.bitlab.authG142.dto.RegistrRequestDTO;
import kz.bitlab.authG142.model.Permission;
import kz.bitlab.authG142.model.User;
import kz.bitlab.authG142.repository.PermissionRepository;
import kz.bitlab.authG142.repository.UserRepository;
import kz.bitlab.authG142.service.UserService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final String ROLE_USER = "ROLE_USER";

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private PermissionRepository permissionRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(username).orElseThrow(() -> new UsernameNotFoundException("User Not Found"));

//        User user=userRepository.findByEmail(username);
//        if(Objects.isNull(user)){
//            throw new UsernameNotFoundException("User Not Found");
//        }

        return user;
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUser(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
    }

    @Override
    public Boolean signUp(String email, String password, String rePassword, String fullName) {
        Optional<User> u = userRepository.findByEmail(email);
        if (u.isPresent()) {
            return null;
        }

        if (!password.equals(rePassword)) {
            return false;
        }

        List<Permission> list = new ArrayList<>();
        list.add(permissionRepository.findByName(ROLE_USER));

        User newUser = new User();
        newUser.setEmail(email);
        newUser.setPassword(passwordEncoder.encode(password));
        newUser.setFullName(fullName);
        newUser.setPermissions(list);

        userRepository.save(newUser);
        return true;
    }

    private User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (!(authentication instanceof AnonymousAuthenticationToken)) {
            User user = (User) authentication.getPrincipal();
            return user;
        }
        return null;
    }

    @Override
    public Boolean updatePassword(String oldPassword, String newPassword, String reNewPassword) {
        if (!newPassword.equals(reNewPassword)) {
            return false;
        }

        User user = getCurrentUser();
        if (Objects.isNull(user)) {
            return null;
        }

        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            return null;
        }

        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
        return true;
    }
}
