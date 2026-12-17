package course.db.hard.controller;

import course.db.hard.service.JpaAccountService;
import course.db.middle.service.AccountView;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/account")
public class JpaAccountController {
    public record CreateRequest(@NotBlank @Size(max = 120) String firstName,
                                @NotBlank @Size(max = 120) String lastName,
                                @Positive Long socialNetworkId) {
    }

    private final JpaAccountService service;

    public JpaAccountController(JpaAccountService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<AccountView> create(@Valid @RequestBody CreateRequest request) {
        var account = service.create(request.firstName(), request.lastName(), request.socialNetworkId());
        return ResponseEntity.created(URI.create("/account/" + account.id())).body(account);
    }

    @GetMapping
    public List<AccountView> find(@RequestParam("firstName") String firstName) {
        return service.findByName(firstName);
    }
}
