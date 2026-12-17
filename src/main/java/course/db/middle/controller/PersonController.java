package course.db.middle.controller;

import course.db.middle.service.PersonService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.net.URI;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/people")
public class PersonController {
    public record CreateRequest(@NotBlank @Size(max = 40) String phoneNumber) {
    }

    private final PersonService service;

    public PersonController(PersonService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<PersonService.View> create(@Valid @RequestBody CreateRequest request) {
        var result = service.create(request.phoneNumber());
        return ResponseEntity.created(URI.create("/people/" + result.id())).body(result);
    }

    @GetMapping("/{id}")
    public PersonService.View get(@PathVariable("id") long id) {
        return service.get(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/networks/{networkId}")
    public PersonService.View join(@PathVariable("id") long id, @PathVariable("networkId") long networkId) {
        return service.join(id, networkId);
    }

    @DeleteMapping("/{id}/networks/{networkId}")
    public ResponseEntity<Void> leave(@PathVariable("id") long id, @PathVariable("networkId") long networkId) {
        service.leave(id, networkId);
        return ResponseEntity.noContent().build();
    }
}
