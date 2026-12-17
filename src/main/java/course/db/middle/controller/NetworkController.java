package course.db.middle.controller;

import course.db.middle.service.NetworkService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.net.URI;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/networks")
public class NetworkController {
    public record CreateRequest(@NotBlank @Size(max = 120) String name) {
    }

    private final NetworkService service;

    public NetworkController(NetworkService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<NetworkService.View> create(@Valid @RequestBody CreateRequest request) {
        var result = service.create(request.name());
        return ResponseEntity.created(URI.create("/networks/" + result.id())).body(result);
    }

    @GetMapping("/{id}")
    public NetworkService.View get(@PathVariable("id") long id) {
        return service.get(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
