package JP.Asset.Tracking.service;

import JP.Asset.Tracking.dto.CompanyDTO;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface CompanyService {

/*    CompanyDTO createCompany(CompanyDTO dto);


    List<CompanyDTO> getAllCompanies();

    CompanyWithContactsDTO getCompanyWithContacts(Integer companyId);
    CompanyDTO updateCompany(Integer companyId, CompanyDTO dto);
    void deleteCompany(Integer companyId);*/


    String createCompany(CompanyDTO companyDTO);




    // Get company details with contacts
    CompanyDTO getCompany(Integer companyId);

    // Delete company
    String deleteCompany(Integer companyId);

    List<CompanyDTO> getAllCompanies();
    String updateCompany(CompanyDTO companyDTO);

}
