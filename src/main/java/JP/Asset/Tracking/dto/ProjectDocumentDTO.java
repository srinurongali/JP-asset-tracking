package JP.Asset.Tracking.dto;


import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ProjectDocumentDTO {

    private Integer documentId;
    private Integer projectId;
    private String documentType;
}
