package taskmanagement.account;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import taskmanagement.account.dto.RegisterRequest;

@RestController
@RequiredArgsConstructor
public class AccountController {

    private final AccountService service;

    @PostMapping("/api/accounts")
    public void register(@RequestBody @Valid RegisterRequest request) {
        service.register(request);
    }

}
