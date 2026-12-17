package course.db.hard.repository;

import course.db.middle.model.Account;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountJpaRepository extends JpaRepository<Account, Long> {
    List<Account> findAllByFirstNameIgnoreCaseOrderByIdAsc(String firstName);
}
