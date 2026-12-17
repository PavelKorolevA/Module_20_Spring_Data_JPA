package course.db.middle.repository;

import course.db.middle.model.SocialNetwork;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SocialNetworkJpaRepository extends JpaRepository<SocialNetwork, Long> {
}
