package com.workafella.company.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompanyCardResponse {
    private Long id;
    private String companyName;
    private String status;
    private Integer allocatedSeats;
    private Integer meetingHoursUsed;
    private Integer meetingHoursAllocated;
    private String invoiceStatus;
    private String invoiceDueText;
}
