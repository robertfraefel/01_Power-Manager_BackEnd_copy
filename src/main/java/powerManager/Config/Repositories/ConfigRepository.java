package powerManager.Config.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import powerManager.Config.Entities.Config;

@Repository
public interface ConfigRepository extends JpaRepository<Config, Long>{
    //Config findById(long id);
};
