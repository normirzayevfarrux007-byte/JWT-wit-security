package fan.company.springsecuritywithcorsandvault.service;

import fan.company.springsecuritywithcorsandvault.config.security.JwtService;
import fan.company.springsecuritywithcorsandvault.entities.Users;
import fan.company.springsecuritywithcorsandvault.payload.AuthenticationRequest;
import fan.company.springsecuritywithcorsandvault.payload.AuthenticationResponse;
import fan.company.springsecuritywithcorsandvault.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService  {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;



    public AuthenticationResponse authenticate(AuthenticationRequest request) {
        AuthenticationResponse response = new AuthenticationResponse();

        var user = userRepository.findByUsername(request.username())
                .orElse(null);

        if (user == null || !passwordEncoder.matches(request.password(), user.getPassword())) {
            response.setMessage("Invalid username or password");
            return response;
        }

        String token = jwtService.generateToken(user);
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setMessage("Login successful");
        response.setToken(token);
        return response;
    }
}
