package powerManager.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import powerManager.Entities.Consumer;

@Repository
public interface ConsumerRepository  extends JpaRepository<Consumer, Long> {
    Consumer findById(long id);
};

