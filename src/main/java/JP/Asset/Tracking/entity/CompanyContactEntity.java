package JP.Asset.Tracking.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "at_company_contact")
@Getter
@Setter
public class CompanyContactEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "company_id")
    private Integer companyId;

    @Column(name = "contact_id")
    private Integer contactId;

    @Column(name = "is_primary")
    private Boolean isPrimary;
}