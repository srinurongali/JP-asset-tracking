package JP.Asset.Tracking.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="at_project_document")
public class ProjectDocumentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="document_id")
    private Integer documentId;

    @Column(name="project_id")
    private Integer projectId;

    @Column(name="document_type")
    private String documentType;

}