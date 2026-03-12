package JP.Asset.Tracking.repository;

import JP.Asset.Tracking.entity.CompanyContactEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CompanyContactRepository extends JpaRepository<CompanyContactEntity,Integer> {

    List<CompanyContactEntity> findByCompanyId(Integer companyId);
}
