package course.db.controller;

import course.db.service.AccountService;
import jakarta.validation.constraints.Positive;
import java.util.List;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.net.URI;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/account")
public class AccountController {
    public record CreateRequest(@NotBlank @Size(max = 120) String firstName,
                                @NotBlank @Size(max = 120) String lastName,
                                @Positive Long socialNetworkId) {
    }

    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<AccountService.View> create(@Valid @RequestBody CreateRequest request) {
        var account = service.create(request.firstName(), request.lastName(), request.socialNetworkId());
        return ResponseEntity.created(URI.create("/account/" + account.id())).body(account);
    }

    @GetMapping("/{id}")
    public AccountService.View get(@PathVariable("id") long id) {
        return service.get(id);
    }

    @GetMapping
    public List<AccountService.View> find(@RequestParam("firstName") String firstName) {
        return service.findByName(firstName);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
