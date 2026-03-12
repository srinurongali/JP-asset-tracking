package JP.Asset.Tracking.repository;

import JP.Asset.Tracking.entity.ProjectDocumentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List; // <-- needed for returning List

public interface ProjectDocumentRepository extends JpaRepository<ProjectDocumentEntity,Integer> {

    // Custom method to find all documents by project ID
    List<ProjectDocumentEntity> findByProjectId(Integer projectId);
}