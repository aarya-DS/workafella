package com.workafella.visitor;

import com.workafella.visitor.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/visitors")
@RequiredArgsConstructor
public class VisitorController {

    private final VisitorService visitorService;

    @PostMapping
    public VisitorPassResponse createVisitorPass(@RequestBody CreateVisitorPassRequest request) {
        return visitorService.createVisitorPass(request);
    }

    @GetMapping("/company/{companyId}")
    public List<VisitorHistoryResponse> getVisitorHistory(@PathVariable Long companyId) {
        return visitorService.getVisitorHistory(companyId);
    }

    @PatchMapping("/{passId}/approve")
    public VisitorPassResponse approveVisitor(@PathVariable Long passId) {
        return visitorService.approveVisitor(passId);
    }

    @GetMapping("/pass/{id}")
    public VisitorPassDetailsResponse getPass(@PathVariable Long id) {
        return visitorService.getPass(id);
    }

    @PatchMapping("/{passId}/checkin")
    public VisitorCheckResponse checkIn(@PathVariable Long passId) {
        return visitorService.checkInVisitor(passId);
    }

    @PatchMapping("/{passId}/checkout")
    public VisitorCheckResponse checkOut(@PathVariable Long passId) {
        return visitorService.checkOutVisitor(passId);
    }

    @GetMapping
    public List<VisitorPass> getAllVisitors() {
        return visitorService.getAllVisitors();
    }
}