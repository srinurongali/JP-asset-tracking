package JP.Asset.Tracking.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="at_land_owner")
public class LandOwnerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="land_owner_id")
    private Integer landOwnerId;

    @Column(name="project_id")
    private Integer projectId;

    @Column(name="name")
    private String name;

    @Column(name="father_name")
    private String fatherName;

    @Column(name="mobile")
    private String mobile;

    @Column(name="aadhar_last6")
    private String aadharLast6;

    @Column(name="pan_number")
    private String panNumber;

    @Column(name="address")
    private String Landaddress;

}
