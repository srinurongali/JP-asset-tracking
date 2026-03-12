package JP.Asset.Tracking.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="at_project_survey")
public class ProjectSurveyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="survey_id")
    private Integer surveyId;

    @Column(name="project_id")
    private Integer projectId;

    @Column(name="survey_number")
    private String surveyNumber;

}