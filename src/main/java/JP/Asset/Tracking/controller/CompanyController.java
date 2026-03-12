package JP.Asset.Tracking.controller;

import JP.Asset.Tracking.dto.CompanyDTO;
import JP.Asset.Tracking.service.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/company")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class CompanyController {

    private final CompanyService companyService;

    // 1️⃣ Create Company
    @PostMapping
    public String createCompany(@RequestBody CompanyDTO companyDTO) {
        return companyService.createCompany(companyDTO);
    }

    // 2️⃣ Get Company with Contacts
    @GetMapping("/{companyId}")
    public CompanyDTO getCompany(@PathVariable Integer companyId) {
        return companyService.getCompany(companyId);
    }

    // 3️⃣ Delete Company
    @DeleteMapping("/{companyId}")
    public String deleteCompany(@PathVariable Integer companyId) {
        return companyService.deleteCompany(companyId);
    }

    @GetMapping
    public List<CompanyDTO> getAllCompanies() {
        return companyService.getAllCompanies();
    }


    @PutMapping("/{companyId}")
    public String updateCompany(@PathVariable Integer companyId, @RequestBody CompanyDTO companyDTO) {
        companyDTO.setCompanyId(companyId);
        return companyService.updateCompany(companyDTO);
    }

}