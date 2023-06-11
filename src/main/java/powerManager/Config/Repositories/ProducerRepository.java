package powerManager.Config.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import powerManager.Config.Entities.ProducerConfig;

import java.util.List;

@Repository
public interface ProducerRepository extends JpaRepository<ProducerConfig, Long> {
    //ProducerConfig findById(long id);
    List<ProducerConfig> findProducersByConfigurationsId(long id);
}
