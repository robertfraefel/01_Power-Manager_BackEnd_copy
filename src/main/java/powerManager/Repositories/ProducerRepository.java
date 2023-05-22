package powerManager.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import powerManager.Entities.Producer;

@Repository
public interface ProducerRepository extends JpaRepository<Producer, Long> {
    Producer findById(long id);
}
