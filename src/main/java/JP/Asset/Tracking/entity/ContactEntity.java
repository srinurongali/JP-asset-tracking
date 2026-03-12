package JP.Asset.Tracking.entity;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@Setter
@Getter
@Entity
@Table(name = "at_contact_reg")
public class ContactEntity {




    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer contactId;
    @Column(name="contact_name")
    private String contactName;
    @Column(name="phone_number")
    private String phoneNumber;
    @Column(name="email")
    private String email;

}
