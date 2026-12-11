package com.workafella.visitor;

import com.workafella.company.Company;
import com.workafella.company.CompanyRepository;
import com.workafella.email.EmailService;
import com.workafella.visitor.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class VisitorService {

    private final VisitorPassRepository visitorPassRepository;
    private final CompanyRepository companyRepository;
    private final org.springframework.jdbc.core.JdbcTemplate jdbcTemplate;
    private final EmailService emailService;

    @jakarta.annotation.PostConstruct
    public void fixConstraint() {
        try {
            jdbcTemplate.execute(
                    "ALTER TABLE visitor_passes DROP CONSTRAINT IF EXISTS visitor_passes_status_check"
            );
        } catch (Exception e) {
            System.out.println(
                    "Failed to drop constraint: " +
                            e.getMessage()
            );
        }
    }

    public VisitorPassResponse createVisitorPass(
            CreateVisitorPassRequest request) {

        Company company =
                companyRepository.findById(
                                request.getCompanyId()
                        )
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Company not found"
                                )
                        );

        VisitorPass pass =
                VisitorPass.builder()
                        .visitorName(
                                request.getVisitorName()
                        )
                        .visitorEmail(
                                request.getVisitorEmail()
                        )
                        .visitorPhone(
                                request.getVisitorPhone()
                        )
                        .hostName(
                                request.getHostName()
                        )
                        .purpose(
                                request.getPurpose()
                        )
                        .visitDate(
                                LocalDate.parse(
                                        request.getVisitDate()
                                )
                        )
                        .company(company)
                        .status(
                                VisitorStatus.ACTIVE
                        )
                        .visitorCode(
                                "VIS-" +
                                        UUID.randomUUID()
                                                .toString()
                                                .substring(0, 8)
                                                .toUpperCase()
                        )
                        .permittedTime(
                                "09:00 to 17:00"
                        )
                        .documentIdentifier(
                                "AADHAAR : SYS-" +
                                        UUID.randomUUID()
                                                .toString()
                                                .substring(0, 8)
                                                .toUpperCase()
                        )
                        .qrCode(
                                UUID.randomUUID()
                                        .toString()
                        )
                        .createdAt(
                                LocalDateTime.now()
                        )
                        .updatedAt(
                                LocalDateTime.now()
                        )
                        .build();

        VisitorPass saved =
                visitorPassRepository.save(pass);

        emailService.sendVisitorPass(
                saved.getVisitorEmail(),
                saved.getVisitorName(),
                saved.getVisitorCode(),
                saved.getVisitDate().toString(),
                saved.getHostName(),
                saved.getPurpose()
        );

        return VisitorPassResponse.builder()
                .passId(saved.getId())
                .visitorName(
                        saved.getVisitorName()
                )
                .companyName(
                        company.getCompanyName()
                )
                .status(
                        saved.getStatus().name()
                )
                .visitDate(
                        saved.getVisitDate().toString()
                )
                .message(
                        "Visitor Pass Created Successfully"
                )
                .build();
    }

    public List<VisitorHistoryResponse> getVisitorHistory(
            Long companyId) {

        return visitorPassRepository
                .findByCompanyId(companyId)
                .stream()
                .map(pass ->
                        VisitorHistoryResponse.builder()
                                .passId(pass.getId())
                                .visitorName(
                                        pass.getVisitorName()
                                )
                                .hostName(
                                        pass.getHostName()
                                )
                                .purpose(
                                        pass.getPurpose()
                                )
                                .visitDate(
                                        pass.getVisitDate()
                                                .toString()
                                )
                                .status(
                                        pass.getStatus()
                                                .name()
                                )
                                .build()
                )
                .toList();
    }

    public VisitorPassResponse approveVisitor(
            Long passId) {

        VisitorPass pass =
                visitorPassRepository.findById(passId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Visitor not found"
                                )
                        );

        pass.setStatus(
                VisitorStatus.ACTIVE
        );

        VisitorPass saved =
                visitorPassRepository.save(pass);

        return VisitorPassResponse.builder()
                .passId(saved.getId())
                .visitorName(
                        saved.getVisitorName()
                )
                .companyName(
                        saved.getCompany()
                                .getCompanyName()
                )
                .status(
                        saved.getStatus()
                                .name()
                )
                .visitDate(
                        saved.getVisitDate()
                                .toString()
                )
                .message(
                        "Visitor Active Successfully"
                )
                .build();
    }

    public VisitorPassDetailsResponse getPass(
            Long id) {

        VisitorPass pass =
                visitorPassRepository.findById(id)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Visitor Not Found"
                                )
                        );

        return VisitorPassDetailsResponse.builder()
                .id(pass.getId())
                .visitorName(
                        pass.getVisitorName()
                )
                .visitorEmail(
                        pass.getVisitorEmail()
                )
                .visitorPhone(
                        pass.getVisitorPhone()
                )
                .hostName(
                        pass.getHostName()
                )
                .companyName(
                        pass.getCompany()
                                .getCompanyName()
                )
                .purpose(
                        pass.getPurpose()
                )
                .visitDate(
                        pass.getVisitDate()
                )
                .status(
                        pass.getStatus()
                                .name()
                )
                .visitorCode(
                        pass.getVisitorCode()
                )
                .permittedTime(
                        pass.getPermittedTime()
                )
                .documentIdentifier(
                        pass.getDocumentIdentifier()
                )
                .build();
    }

    public VisitorCheckResponse checkInVisitor(
            Long passId) {

        VisitorPass pass =
                visitorPassRepository.findById(passId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Visitor Not Found"
                                )
                        );

        if (pass.getStatus()
                != VisitorStatus.ACTIVE) {

            throw new RuntimeException(
                    "Visitor must be ACTIVE before check-in"
            );
        }

        pass.setStatus(
                VisitorStatus.CHECKED_IN
        );

        pass.setCheckInTime(
                LocalDateTime.now()
        );

        VisitorPass saved =
                visitorPassRepository.save(pass);

        return VisitorCheckResponse.builder()
                .passId(saved.getId())
                .visitorName(
                        saved.getVisitorName()
                )
                .status(
                        saved.getStatus()
                                .name()
                )
                .message(
                        "Visitor Checked In Successfully"
                )
                .build();
    }

    public VisitorCheckResponse checkOutVisitor(
            Long passId) {

        VisitorPass pass =
                visitorPassRepository.findById(passId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Visitor Not Found"
                                )
                        );

        if (pass.getStatus()
                != VisitorStatus.CHECKED_IN) {

            throw new RuntimeException(
                    "Visitor must be CHECKED_IN before checkout"
            );
        }

        pass.setStatus(
                VisitorStatus.CHECKED_OUT
        );

        pass.setCheckOutTime(
                LocalDateTime.now()
        );

        VisitorPass saved =
                visitorPassRepository.save(pass);

        return VisitorCheckResponse.builder()
                .passId(saved.getId())
                .visitorName(
                        saved.getVisitorName()
                )
                .status(
                        saved.getStatus()
                                .name()
                )
                .message(
                        "Visitor Checked Out Successfully"
                )
                .build();
    }

    public List<VisitorPass> getAllVisitors() {
        return visitorPassRepository.findAll();
    }
}