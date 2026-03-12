package JP.Asset.Tracking.repository;

import JP.Asset.Tracking.entity.CompanyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CompanyRepository extends JpaRepository<CompanyEntity, Integer>{



}
