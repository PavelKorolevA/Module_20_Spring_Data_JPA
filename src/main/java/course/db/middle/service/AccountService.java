package course.db.middle.service;

import course.db.middle.model.Account;
import course.db.middle.repository.HibernateAccountRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional(readOnly = true)
public class AccountService {
    private final HibernateAccountRepository accounts;

    public AccountService(HibernateAccountRepository accounts) {
        this.accounts = accounts;
    }

    public AccountView get(long id) {
        return AccountView.from(requireAccount(id));
    }

    @Transactional
    public void delete(long id) {
        accounts.delete(requireAccount(id));
    }

    private Account requireAccount(long id) {
        return accounts.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Аккаунт не найден."));
    }
}
