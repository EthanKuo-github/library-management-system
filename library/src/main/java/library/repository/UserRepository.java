package library.repository;

import library.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long>{
    /**
     * @param phoneNumber
     * @return User
     */
    Optional<User> findByPhoneNumber(String phoneNumber);

    /**
     * @param phoneNumber
     * @return phoneNumber exists or not
     */
    boolean existsByPhoneNumber(String phoneNumber);
}