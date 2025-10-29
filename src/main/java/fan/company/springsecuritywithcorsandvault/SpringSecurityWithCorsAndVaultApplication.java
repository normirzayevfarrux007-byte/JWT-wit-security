package fan.company.springsecuritywithcorsandvault;

import fan.company.springsecuritywithcorsandvault.config.security.MyConfiguration;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

import java.util.logging.Logger;

@SpringBootApplication
@EnableConfigurationProperties(MyConfiguration.class)
public class SpringSecurityWithCorsAndVaultApplication  implements CommandLineRunner {

    private final MyConfiguration configuration;

    public SpringSecurityWithCorsAndVaultApplication(MyConfiguration configuration) {
        this.configuration = configuration;
    }
    public static void main(String[] args) {
        SpringApplication.run(SpringSecurityWithCorsAndVaultApplication.class, args);
    }
    @Override
    public void run(String... args) {

        System.out.println(configuration.getPassword());
        System.out.println(configuration.getUsername());

    }
}
