package powerManager.Controller.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import powerManager.Controller.Entities.LastConfig;

public interface LastConfigRepository extends JpaRepository<LastConfig , Long> {
}
