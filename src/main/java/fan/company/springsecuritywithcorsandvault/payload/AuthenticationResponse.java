package fan.company.springsecuritywithcorsandvault.payload;

import lombok.Data;

@Data
public class AuthenticationResponse{
    private String firstName;
    private String lastName;
    private String message;
    private String token;
}
