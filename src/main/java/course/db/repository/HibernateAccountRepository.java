package course.db.repository;

import course.db.model.Account;
import jakarta.persistence.EntityManager;
import java.util.Optional;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

@Repository
public class HibernateAccountRepository {
    private final EntityManager entityManager;

    public HibernateAccountRepository(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public Optional<Account> findById(long id) {
        return Optional.ofNullable(session().find(Account.class, id));
    }

    public void delete(Account account) {
        session().remove(account);
    }

    private Session session() {
        return entityManager.unwrap(Session.class);
    }
}
