package JP.Asset.Tracking.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;


@Setter
@Getter
public class ProjectDTO {

    private Integer projectId;
    private Integer companyId;
    private String projectName;
    private String address;
    private Integer villageId;
    private String extent;
    private String businessModel;
    private String projectType;
    private String projectPhase;
    private String remarks;
    private String addedBy;
    private String addedIp;
    private LocalDateTime addedOn;
    private String modifiedBy;
    private LocalDateTime modifiedOn;
    private String modifiedIp;

    private List<LandOwnerDTO> landOwners;
    private List<ProjectSurveyDTO> surveys;
    private List<ProjectDocumentDTO> documents;



}
