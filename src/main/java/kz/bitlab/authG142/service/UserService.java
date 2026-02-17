package kz.bitlab.authG142.service;

import kz.bitlab.authG142.dto.RegistrRequestDTO;
import kz.bitlab.authG142.model.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;

public interface UserService extends UserDetailsService {
    List<User> getAllUsers();

    User getUser(Long id);

    Boolean signUp(String email, String password, String rePassword, String fullName);

    Boolean updatePassword(String oldPassword, String newPassword, String reNewPassword);
}
