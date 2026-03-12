package JP.Asset.Tracking.service.imp;

import JP.Asset.Tracking.dto.CompanyDTO;
import JP.Asset.Tracking.dto.ContactDTO;
import JP.Asset.Tracking.entity.CompanyContactEntity;
import JP.Asset.Tracking.entity.CompanyEntity;
import JP.Asset.Tracking.entity.ContactEntity;
import JP.Asset.Tracking.repository.CompanyContactRepository;
import JP.Asset.Tracking.repository.CompanyRepository;
import JP.Asset.Tracking.repository.ContactRepository;
import JP.Asset.Tracking.service.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;
    private final ContactRepository contactRepository;
    private final CompanyContactRepository companyContactRepository;

    // 1️⃣ Create Company
    @Override
    @Transactional
    public String createCompany(CompanyDTO companyDTO) {
        CompanyEntity company = mapToEntity(companyDTO);

        company.setStatusId(34); // Active by default
        company.setAddedBy("ADMIN");
        company.setAddedIp("127.0.0.1");
        company.setAddedOn(LocalDateTime.now());
        company.setModifiedBy("ADMIN");
        company.setModifiedIp("127.0.0.1");
        company.setModifiedOn(LocalDateTime.now());

        CompanyEntity savedCompany = companyRepository.save(company);

        saveContacts(companyDTO.getContacts(), savedCompany.getCompanyId());

        return "Company created successfully";
    }

    // 2️⃣ Update Company
    @Override
    @Transactional
    public String updateCompany(CompanyDTO companyDTO) {
        CompanyEntity company = companyRepository.findById(companyDTO.getCompanyId())
                .orElseThrow(() -> new RuntimeException("Company not found"));

        updateEntityFromDTO(companyDTO, company);
        company.setModifiedBy("ADMIN");
        company.setModifiedIp("127.0.0.1");
        company.setModifiedOn(LocalDateTime.now());

        companyRepository.save(company);

        // Remove old contact mappings
        List<CompanyContactEntity> oldMappings = companyContactRepository.findByCompanyId(company.getCompanyId());
        companyContactRepository.deleteAll(oldMappings);

        // Save new contacts
        saveContacts(companyDTO.getContacts(), company.getCompanyId());

        return "Company updated successfully";
    }

    // 3️⃣ Soft Delete Company
    @Override
    @Transactional
    public String deleteCompany(Integer companyId) {

        CompanyEntity company = companyRepository.findById(companyId)
                .orElseThrow(() -> new RuntimeException("Company not found"));

        // Soft delete → mark inactive
        company.setStatusId(35);

        company.setModifiedBy("ADMIN");
        company.setModifiedIp("127.0.0.1");
        company.setModifiedOn(LocalDateTime.now());

        companyRepository.save(company);

        return "Company marked as inactive successfully";
    }

    // 4️⃣ Get Company with Contacts (only active)
    @Override
    public CompanyDTO getCompany(Integer companyId) {
        CompanyEntity company = companyRepository.findById(companyId)
                .filter(c -> c.getStatusId() == 34) // Active only
                .orElseThrow(() -> new RuntimeException("Company not found or inactive"));

        CompanyDTO companyDTO = mapToDTO(company);

        List<ContactDTO> contacts = companyContactRepository.findByCompanyId(companyId).stream()
                .map(mapping -> {
                    ContactEntity contact = contactRepository.findById(mapping.getContactId()).orElse(null);
                    if (contact == null) return null;

                    ContactDTO dto = new ContactDTO();
                    dto.setContactId(contact.getContactId());
                    dto.setContactName(contact.getContactName());
                    dto.setPhoneNumber(contact.getPhoneNumber());
                    dto.setEmail(contact.getEmail());
                    dto.setIsPrimary(mapping.getIsPrimary());
                    return dto;
                })
                .filter(c -> c != null)
                .collect(Collectors.toList());

        companyDTO.setContacts(contacts);
        return companyDTO;
    }

    // 5️⃣ Get All Active Companies
    @Override
    public List<CompanyDTO> getAllCompanies() {

        return companyRepository.findAll().stream()
                .filter(c -> c.getStatusId() != null && c.getStatusId() == 34)
                .map(company -> {

                    CompanyDTO dto = mapToDTO(company);

                    List<ContactDTO> contacts = companyContactRepository
                            .findByCompanyId(company.getCompanyId())
                            .stream()
                            .map(mapping -> {

                                ContactEntity contact =
                                        contactRepository.findById(mapping.getContactId()).orElse(null);

                                if (contact == null) return null;

                                ContactDTO contactDTO = new ContactDTO();
                                contactDTO.setContactId(contact.getContactId());
                                contactDTO.setContactName(contact.getContactName());
                                contactDTO.setPhoneNumber(contact.getPhoneNumber());
                                contactDTO.setEmail(contact.getEmail());
                                contactDTO.setIsPrimary(mapping.getIsPrimary());

                                return contactDTO;

                            })
                            .filter(c -> c != null)
                            .collect(Collectors.toList());

                    dto.setContacts(contacts);

                    return dto;

                })
                .collect(Collectors.toList());
    }

    // ======= Helper Methods =======

    // Save contacts
    private void saveContacts(List<ContactDTO> contacts, Integer companyId) {
        if (contacts == null || contacts.isEmpty()) return;

        long primaryCount = contacts.stream()
                .filter(c -> c.getIsPrimary() != null && c.getIsPrimary())
                .count();
        if (primaryCount > 1) {
            throw new RuntimeException("Only one primary contact allowed per company");
        }

        contacts.stream()
                .filter(c -> c != null)
                .forEach(contactDTO -> {
                    ContactEntity contact = new ContactEntity();
                    contact.setContactName(contactDTO.getContactName());
                    contact.setPhoneNumber(contactDTO.getPhoneNumber());
                    contact.setEmail(contactDTO.getEmail());

                    ContactEntity savedContact = contactRepository.save(contact);

                    CompanyContactEntity mapping = new CompanyContactEntity();
                    mapping.setCompanyId(companyId);
                    mapping.setContactId(savedContact.getContactId());
                    mapping.setIsPrimary(contactDTO.getIsPrimary() != null && contactDTO.getIsPrimary());

                    companyContactRepository.save(mapping);
                });
    }

    // Map DTO -> Entity
    private CompanyEntity mapToEntity(CompanyDTO dto) {
        CompanyEntity entity = new CompanyEntity();
        entity.setCompanyName(dto.getCompanyName());
        entity.setPanNumber(dto.getPanNumber());
        entity.setGstNumber(dto.getGstNumber());
        entity.setAddressLine1(dto.getAddressLine1());
        entity.setAddressLine2(dto.getAddressLine2());
        entity.setCity(dto.getCity());
        entity.setState(dto.getState());
        entity.setPinCode(dto.getPinCode());
        entity.setRemarks(dto.getRemarks());
        entity.setCompanyType(dto.getCompanyType());
        return entity;
    }

    // Update entity from DTO
    private void updateEntityFromDTO(CompanyDTO dto, CompanyEntity entity) {
        entity.setCompanyName(dto.getCompanyName());
        entity.setPanNumber(dto.getPanNumber());
        entity.setGstNumber(dto.getGstNumber());
        entity.setAddressLine1(dto.getAddressLine1());
        entity.setAddressLine2(dto.getAddressLine2());
        entity.setCity(dto.getCity());
        entity.setState(dto.getState());
        entity.setPinCode(dto.getPinCode());
        entity.setRemarks(dto.getRemarks());
        entity.setCompanyType(dto.getCompanyType());
    }

    // Map Entity -> DTO
    private CompanyDTO mapToDTO(CompanyEntity company) {
        CompanyDTO dto = new CompanyDTO();
        dto.setCompanyId(company.getCompanyId());
        dto.setCompanyName(company.getCompanyName());
        dto.setPanNumber(company.getPanNumber());
        dto.setGstNumber(company.getGstNumber());
        dto.setAddressLine1(company.getAddressLine1());
        dto.setAddressLine2(company.getAddressLine2());
        dto.setCity(company.getCity());
        dto.setState(company.getState());
        dto.setPinCode(company.getPinCode());
        dto.setRemarks(company.getRemarks());
        dto.setStatusId(company.getStatusId());
        dto.setCompanyType(company.getCompanyType());
        dto.setAddedBy(company.getAddedBy());
        dto.setAddedIp(company.getAddedIp());
        dto.setModifiedBy(company.getModifiedBy());
        dto.setModifiedIp(company.getModifiedIp());
        return dto;
    }
}