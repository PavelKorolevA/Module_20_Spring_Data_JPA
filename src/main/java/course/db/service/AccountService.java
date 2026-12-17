package course.db.service;

import course.db.model.Account;
import course.db.model.SocialNetwork;
import course.db.repository.AccountJpaRepository;
import course.db.repository.HibernateAccountRepository;
import course.db.repository.SocialNetworkJpaRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional(readOnly = true)
public class AccountService {
    public record View(Long id, String firstName, String lastName, Long socialNetworkId) {
        static View from(Account account) {
            var network = account.getSocialNetwork();
            return new View(account.getId(), account.getFirstName(), account.getLastName(),
                    network == null ? null : network.getId());
        }
    }

    private final AccountJpaRepository accounts;
    private final HibernateAccountRepository hibernate;
    private final SocialNetworkJpaRepository networks;

    public AccountService(AccountJpaRepository accounts, HibernateAccountRepository hibernate,
                          SocialNetworkJpaRepository networks) {
        this.accounts = accounts;
        this.hibernate = hibernate;
        this.networks = networks;
    }

    @Transactional
    public View create(String firstName, String lastName, Long networkId) {
        SocialNetwork network = networkId == null ? null : networks.findById(networkId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Соцсеть не найдена."));
        return View.from(accounts.save(new Account(firstName.strip(), lastName.strip(), network)));
    }

    public View get(long id) {
        return View.from(requireAccount(id));
    }

    public List<View> findByName(String firstName) {
        if (firstName.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Имя не может быть пустым.");
        }
        return accounts.findAllByFirstNameIgnoreCaseOrderByIdAsc(firstName.strip()).stream()
                .map(View::from).toList();
    }

    @Transactional
    public void delete(long id) {
        hibernate.delete(requireAccount(id));
    }

    private Account requireAccount(long id) {
        return hibernate.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Аккаунт не найден."));
    }
}
