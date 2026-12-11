package com.workafella.company;

import com.workafella.company.dto.CompanyDashboardResponse;
import com.workafella.company.dto.CreateCompanyRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/companies")
@RequiredArgsConstructor
public class CompanyController {

    private final CompanyService companyService;

    @PostMapping
    public Company createCompany(
            @RequestBody CreateCompanyRequest request) {

        return companyService.createCompany(request);
    }

    @GetMapping
    public List<Company> getAllCompanies() {
        return companyService.getAllCompanies();
    }

    @GetMapping("/{id}")
    public Company getCompany(@PathVariable Long id) {
        return companyService.getCompany(id);
    }

    @GetMapping("/dashboard")
    public CompanyDashboardResponse getCompanyDashboard() {
        return companyService.getCompanyDashboard();
    }
}