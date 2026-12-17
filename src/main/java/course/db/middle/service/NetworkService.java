package course.db.middle.service;

import course.db.middle.model.Account;
import course.db.middle.model.Person;
import course.db.middle.model.SocialNetwork;
import course.db.middle.repository.SocialNetworkJpaRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional(readOnly = true)
public class NetworkService {
    public record View(Long id, String name, List<Long> personIds, List<Long> accountIds) {
        static View from(SocialNetwork network) {
            return new View(network.getId(), network.getName(),
                    network.getPeople().stream().map(Person::getId).sorted().toList(),
                    network.getAccounts().stream().map(Account::getId).sorted().toList());
        }
    }

    private final SocialNetworkJpaRepository networks;

    public NetworkService(SocialNetworkJpaRepository networks) {
        this.networks = networks;
    }

    @Transactional
    public View create(String name) {
        return View.from(networks.save(new SocialNetwork(name.strip())));
    }

    public View get(long id) {
        return View.from(require(id));
    }

    @Transactional
    public void delete(long id) {
        SocialNetwork network = require(id);
        if (!network.getAccounts().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Сначала удалите аккаунты из соцсети.");
        }
        for (Person member : network.getPeople()) {
            member.leave(network);
        }
        networks.flush();
        networks.delete(network);
    }

    SocialNetwork require(long id) {
        return networks.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Соцсеть не найдена."));
    }
}
