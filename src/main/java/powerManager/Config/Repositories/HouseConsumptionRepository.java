package powerManager.Config.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import powerManager.Config.Entities.HouseConsumptionConfig;

import java.util.List;

public interface HouseConsumptionRepository extends JpaRepository<HouseConsumptionConfig, Long> {
    List<HouseConsumptionConfig> findHouseConsumptionByConfigurationsId(long id);
}
