package JP.Asset.Tracking.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;


@Setter
@Getter
public class CompanyDTO {


    private Integer companyId;
    private String companyName;
    private String panNumber;
    private String gstNumber;
    private String addressLine1;
    private String addressLine2;
    private String city;
    private String state;
    private String pinCode;
    private String remarks;
    private Integer statusId;
    private String addedBy;
    private String addedIp;
    private LocalDateTime addedOn;
    private String modifiedBy;
    private LocalDateTime modifiedOn;
    private String modifiedIp;
    private String companyType;
    private List<ContactDTO> contacts;




}
