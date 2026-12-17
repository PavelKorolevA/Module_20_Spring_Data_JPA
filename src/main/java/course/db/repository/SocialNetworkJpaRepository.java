package course.db.repository;

import course.db.model.SocialNetwork;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SocialNetworkJpaRepository extends JpaRepository<SocialNetwork, Long> {
}
