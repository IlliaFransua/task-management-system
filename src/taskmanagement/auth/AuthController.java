package taskmanagement.auth;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import taskmanagement.auth.dto.TokenResponse;
import taskmanagement.security.JwtService;
import taskmanagement.security.UserDetailsAdapter;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private final JwtService jwtService;

    @PostMapping("/api/auth/token")
    public TokenResponse generate(@AuthenticationPrincipal UserDetailsAdapter userDetailsAdapter) {
        String token = jwtService.generateToken(userDetailsAdapter);
        return new TokenResponse(token);
    }
}
