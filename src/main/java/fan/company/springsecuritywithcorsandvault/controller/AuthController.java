package fan.company.springsecuritywithcorsandvault.controller;

import fan.company.springsecuritywithcorsandvault.payload.AuthenticationRequest;
import fan.company.springsecuritywithcorsandvault.payload.AuthenticationResponse;
import fan.company.springsecuritywithcorsandvault.repositories.UserRepository;
import fan.company.springsecuritywithcorsandvault.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<AuthenticationResponse> login(
            @RequestBody AuthenticationRequest request
    ) {
        AuthenticationResponse response = authService.authenticate(request);
        return ResponseEntity.ok(response);
    }

}
