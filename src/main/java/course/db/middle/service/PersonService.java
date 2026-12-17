package course.db.middle.service;

import course.db.middle.model.Person;
import course.db.middle.model.SocialNetwork;
import course.db.middle.repository.PersonJpaRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional(readOnly = true)
public class PersonService {
    public record View(Long id, String phoneNumber, List<Long> networkIds) {
        static View from(Person person) {
            return new View(person.getId(), person.getPhoneNumber(),
                    person.getNetworks().stream().map(SocialNetwork::getId).sorted().toList());
        }
    }

    private final PersonJpaRepository people;
    private final NetworkService networks;

    public PersonService(PersonJpaRepository people, NetworkService networks) {
        this.people = people;
        this.networks = networks;
    }

    @Transactional
    public View create(String phoneNumber) {
        return View.from(people.save(new Person(phoneNumber.strip())));
    }

    public View get(long id) {
        return View.from(require(id));
    }

    @Transactional
    public void delete(long id) {
        Person person = require(id);
        for (SocialNetwork network : person.getNetworks()) {
            person.leave(network);
        }
        people.delete(person);
    }

    @Transactional
    public View join(long id, long networkId) {
        Person person = require(id);
        person.join(networks.require(networkId));
        return View.from(person);
    }

    @Transactional
    public void leave(long id, long networkId) {
        require(id).leave(networks.require(networkId));
    }

    private Person require(long id) {
        return people.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Человек не найден."));
    }
}
