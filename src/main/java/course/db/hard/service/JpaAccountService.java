package course.db.hard.service;

import course.db.hard.repository.AccountJpaRepository;
import course.db.middle.model.Account;
import course.db.middle.model.SocialNetwork;
import course.db.middle.repository.SocialNetworkJpaRepository;
import course.db.middle.service.AccountView;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional(readOnly = true)
public class JpaAccountService {
    private final AccountJpaRepository accounts;
    private final SocialNetworkJpaRepository networks;

    public JpaAccountService(AccountJpaRepository accounts, SocialNetworkJpaRepository networks) {
        this.accounts = accounts;
        this.networks = networks;
    }

    @Transactional
    public AccountView create(String firstName, String lastName, Long networkId) {
        SocialNetwork network = networkId == null ? null : networks.findById(networkId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Соцсеть не найдена."));
        return AccountView.from(accounts.save(new Account(firstName.strip(), lastName.strip(), network)));
    }

    public List<AccountView> findByName(String firstName) {
        if (firstName.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Имя не может быть пустым.");
        }
        return accounts.findAllByFirstNameIgnoreCaseOrderByIdAsc(firstName.strip()).stream()
                .map(AccountView::from).toList();
    }
}
