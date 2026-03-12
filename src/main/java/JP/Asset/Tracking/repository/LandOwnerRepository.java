package JP.Asset.Tracking.repository;

import JP.Asset.Tracking.entity.LandOwnerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LandOwnerRepository extends JpaRepository<LandOwnerEntity,Integer> {

    List<LandOwnerEntity> findByProjectId(Integer projectId);


}
