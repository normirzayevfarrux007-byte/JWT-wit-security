package fan.company.springsecuritywithcorsandvault.repositories;

import fan.company.springsecuritywithcorsandvault.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RolesRepository extends JpaRepository<Role, UUID> {
}
