package fan.company.springsecuritywithcorsandvault.components;

import fan.company.springsecuritywithcorsandvault.entities.Role;
import fan.company.springsecuritywithcorsandvault.entities.Users;
import fan.company.springsecuritywithcorsandvault.repositories.RolesRepository;
import fan.company.springsecuritywithcorsandvault.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final RolesRepository rolesRepository;
    private final UserRepository userRepository;

    @Value("${spring.sql.init.mode}") // Внедрение значения из application.properties в переменную initModeType
    private String initModeType;


    @Override
    public void run(String... args) throws Exception {

        try{
            if (initModeType.equals("always")) {
                Role role = Role.builder().name("ROLE_USER").build();
                Role admin = Role.builder().name("ROLE_ADMIN").build();
                rolesRepository.save(role);
                rolesRepository.save(admin);

                Users user = Users.builder()
                        .firstName("Abdullayev")
                        .lastName("Valiyev")
                        .username("user")
                        .password("password")
                        .roles(role)
                        .build();
                userRepository.save(user);

                Users adminUser = Users.builder()
                        .firstName("Vali")
                        .lastName("Botirov")
                        .username("admin")
                        .password("password")
                        .roles(admin)
                        .build();
                userRepository.save(adminUser);
            }
        } catch (Exception e) {
            System.out.println("DataLoder - " + e.getMessage()); // Обработка и вывод ошибок инициализации данных
        }
    }
}
