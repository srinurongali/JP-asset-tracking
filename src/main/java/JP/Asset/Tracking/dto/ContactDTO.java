package JP.Asset.Tracking.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ContactDTO {

    private Integer contactId;
    private String contactName;
    private String phoneNumber;
    private String email;
    private Boolean isPrimary;
}