package fan.company.springsecuritywithcorsandvault.payload;

public record AuthenticationRequest(
        String username,
        String password
) {}
