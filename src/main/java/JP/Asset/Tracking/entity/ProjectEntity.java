package JP.Asset.Tracking.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "at_project_reg")
public class ProjectEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="project_id")
    private Integer projectId;

    @Column(name="company_id")
    private Integer companyId;

    @Column(name="project_name")
    private String projectName;

    @Column(name="address")
    private String address;

    @Column(name="village_id")
    private Integer villageId;

    @Column(name="extent")
    private String extent;

    @Column(name="business_model")
    private String businessModel;

    @Column(name="project_type")
    private String projectType;

    @Column(name="project_phase")
    private String projectPhase;

    @Column(name="remarks")
    private String remarks;

    @Column(name="status_id")
    private Integer statusId;

    @Column(name="added_by")
    private String addedBy;

    @Column(name="added_ip")
    private String addedIp;

    @Column(name="added_on")
    private LocalDateTime addedOn;

    @Column(name="modified_by")
    private String modifiedBy;

    @Column(name="modified_on")
    private LocalDateTime modifiedOn;

    @Column(name="modified_ip")
    private String modifiedIp;

}