package JP.Asset.Tracking.repository;

import JP.Asset.Tracking.entity.ProjectSurveyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProjectSurveyRepository extends JpaRepository<ProjectSurveyEntity,Integer> {

    List<ProjectSurveyEntity> findByProjectId(Integer projectId);



}
