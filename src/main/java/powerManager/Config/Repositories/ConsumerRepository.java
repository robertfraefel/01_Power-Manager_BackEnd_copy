package powerManager.Config.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import powerManager.Config.Entities.ConsumerConfig;

import java.util.List;

@Repository
public interface ConsumerRepository  extends JpaRepository<ConsumerConfig, Long> {
    //ConsumerConfig findById(long id);
    List<ConsumerConfig> findConsumersByConfigurationsId(long id);
};

