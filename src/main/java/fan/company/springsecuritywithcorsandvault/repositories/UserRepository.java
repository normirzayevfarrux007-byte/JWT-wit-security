package fan.company.springsecuritywithcorsandvault.repositories;

import fan.company.springsecuritywithcorsandvault.entities.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<Users, UUID> {

    Optional <Users> findByUsername(String username);
}
