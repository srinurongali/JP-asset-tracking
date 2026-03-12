package JP.Asset.Tracking.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "at_company_reg")
@Getter
@Setter
public class CompanyEntity {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Integer companyId;

        @Column(name = "company_name")
        private String companyName;

        @Column(name = "pan_number")
        private String panNumber;

        @Column(name = "gst_number")
        private String gstNumber;

        @Column(name = "address_line1")
        private String addressLine1;

        @Column(name = "address_line2")
        private String addressLine2;

        @Column(name = "city")
        private String city;

        @Column(name = "state")
        private String state;

        @Column(name = "pin_code")
        private String pinCode;

        @Column(name = "remarks")
        private String remarks;

        @Column(name = "status_id")
        private Integer statusId;

        @Column(name = "added_by")
        private String addedBy;

        @Column(name = "added_ip")
        private String addedIp;

        @Column(name = "added_on")
        private LocalDateTime addedOn;

        @Column(name = "modified_by")
        private String modifiedBy;

        @Column(name = "modified_on")
        private LocalDateTime modifiedOn;

        @Column(name = "modified_ip")
        private String modifiedIp;

        @Column(name = "company_type")
        private String companyType;
}