package kz.bitlab.authG142.repository;

import kz.bitlab.authG142.model.Permission;
import kz.bitlab.authG142.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
