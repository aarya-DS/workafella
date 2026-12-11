package com.workafella.dashboard;

import com.workafella.company.CompanyRepository;
import com.workafella.dashboard.dto.ClientDashboardResponse;
import com.workafella.dashboard.dto.DashboardResponse;
import com.workafella.dashboard.dto.MeetingAnalyticsResponse;
import com.workafella.dashboard.dto.OccupancyResponse;
import com.workafella.dashboard.dto.RevenueAnalyticsResponse;
import com.workafella.dashboard.dto.VisitorAnalyticsResponse;
import com.workafella.invoice.Invoice;
import com.workafella.invoice.InvoiceRepository;
import com.workafella.invoice.InvoiceStatus;
import com.workafella.meeting.MeetingBookingRepository;
import com.workafella.meeting.MeetingRoomRepository;
import com.workafella.user.Role;
import com.workafella.user.UserRepository;
import com.workafella.visitor.VisitorPassRepository;
import com.workafella.visitor.VisitorStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final CompanyRepository companyRepository;
    private final UserRepository userRepository;
    private final InvoiceRepository invoiceRepository;
    private final MeetingRoomRepository meetingRoomRepository;
    private final MeetingBookingRepository meetingBookingRepository;
    private final VisitorPassRepository visitorPassRepository;

    // ✅ MAIN DASHBOARD API (overview cards)
    public DashboardResponse getDashboard() {

        return DashboardResponse.builder()
                .totalCompanies(getTotalCompanies())
                .totalClients(getTotalClients())
                .totalInvoices(getTotalInvoices())

                .pendingInvoices(getPendingInvoices())
                .paidInvoices(getPaidInvoices())

                .totalMeetingRooms(getTotalMeetingRooms())
                .totalBookings(getTotalBookings())

                .totalVisitors(getTotalVisitors())
                .activeVisitors(getActiveVisitors())
                .checkedInVisitors(getCheckedInVisitors())
                .checkedOutVisitors(getCheckedOutVisitors())
                .expiredVisitors(getExpiredVisitors())
                .build();
    }

    public RevenueAnalyticsResponse getRevenueAnalytics() {
        java.util.List<Invoice> invoices = invoiceRepository.findAll();
        double total = invoices.stream().mapToDouble(i -> i.getTotalAmount() != null ? i.getTotalAmount() : 0.0).sum();
        double paid = invoices.stream().filter(i -> i.getStatus() == InvoiceStatus.PAID).mapToDouble(i -> i.getTotalAmount() != null ? i.getTotalAmount() : 0.0).sum();
        double pending = invoices.stream().filter(i -> i.getStatus() == InvoiceStatus.PENDING).mapToDouble(i -> i.getTotalAmount() != null ? i.getTotalAmount() : 0.0).sum();

        return RevenueAnalyticsResponse.builder()
                .totalRevenue(total)
                .paidRevenue(paid)
                .pendingRevenue(pending)
                .build();
    }

    public OccupancyResponse getOccupancy() {
        int totalSeats = 1000; // Placeholder total capacity
        java.util.List<com.workafella.company.Company> companies = companyRepository.findAll();
        int allocated = companies.stream().mapToInt(c -> c.getAllocatedSeats() != null ? c.getAllocatedSeats() : 0).sum();
        double percentage = totalSeats > 0 ? ((double) allocated / totalSeats) * 100 : 0.0;

        return OccupancyResponse.builder()
                .totalSeats(totalSeats)
                .allocatedSeats(allocated)
                .occupancyPercentage(percentage)
                .build();
    }

    public VisitorAnalyticsResponse getVisitorAnalytics() {
        return VisitorAnalyticsResponse.builder()
                .activeVisitors(getActiveVisitors())
                .checkedInVisitors(getCheckedInVisitors())
                .checkedOutVisitors(getCheckedOutVisitors())
                .expiredVisitors(getExpiredVisitors())
                .build();
    }

    public MeetingAnalyticsResponse getMeetingAnalytics() {
        return MeetingAnalyticsResponse.builder()
                .totalRooms(getTotalMeetingRooms())
                .totalBookings(getTotalBookings())
                .build();
    }

    // =========================
    // 📊 COMPANY & USER METRICS
    // =========================

    private long getTotalCompanies() {
        return companyRepository.count();
    }

    private long getTotalClients() {
        return userRepository.countByRole(Role.CLIENT);
    }

    // =========================
    // 💰 INVOICE METRICS
    // =========================

    private long getTotalInvoices() {
        return invoiceRepository.count();
    }

    private long getPendingInvoices() {
        return invoiceRepository.countByStatus(InvoiceStatus.PENDING);
    }

    private long getPaidInvoices() {
        return invoiceRepository.countByStatus(InvoiceStatus.PAID);
    }

    // =========================
    // 🏢 MEETING METRICS
    // =========================

    private long getTotalMeetingRooms() {
        return meetingRoomRepository.count();
    }

    private long getTotalBookings() {
        return meetingBookingRepository.count();
    }

    // =========================
    // 👥 VISITOR METRICS
    // =========================

    private long getTotalVisitors() {
        return visitorPassRepository.count();
    }

    private long getActiveVisitors() {
        return visitorPassRepository.countByStatus(VisitorStatus.ACTIVE);
    }

    private long getCheckedInVisitors() {
        return visitorPassRepository.countByStatus(VisitorStatus.CHECKED_IN);
    }

    private long getCheckedOutVisitors() {
        return visitorPassRepository.countByStatus(VisitorStatus.CHECKED_OUT);
    }

    private long getExpiredVisitors() {
        return visitorPassRepository.countByStatus(VisitorStatus.EXPIRED);
    }
    public ClientDashboardResponse getClientDashboard(
        Long companyId
) {

    long bookings =
            meetingBookingRepository
                    .findByCompanyId(companyId)
                    .size();

    long visitors =
            visitorPassRepository
                    .findByCompanyId(companyId)
                    .stream()
                    .filter(v ->
                            v.getStatus()
                                    == VisitorStatus.ACTIVE
                    )
                    .count();

    long invoices =
            invoiceRepository
                    .findByCompanyId(companyId)
                    .size();

    double invoiceAmount =
            invoiceRepository
                    .findByCompanyId(companyId)
                    .stream()
                    .mapToDouble(i ->
                            i.getTotalAmount() == null
                                    ? 0
                                    : i.getTotalAmount()
                    )
                    .sum();

    double usedHours =
            meetingBookingRepository
                    .findByCompanyId(companyId)
                    .stream()
                    .mapToDouble(b ->
                            java.time.Duration
                                    .between(
                                            b.getStartTime(),
                                            b.getEndTime()
                                    )
                                    .toMinutes()
                                    / 60.0
                    )
                    .sum();

    double quota = 39.0;

    double remaining =
            quota - usedHours;

    double percentage =
            (usedHours / quota) * 100;

    long meetingsToday =
            meetingBookingRepository
                    .findByCompanyId(companyId)
                    .stream()
                    .filter(b ->
                            b.getStartTime()
                                    .toLocalDate()
                                    .equals(
                                            java.time.LocalDate.now()
                                    )
                    )
                    .count();

    return ClientDashboardResponse.builder()

            .totalBookings(bookings)

            .meetingsToday(meetingsToday)

            .activeVisitors(visitors)

            .totalInvoices(invoices)

            .invoiceAmount(invoiceAmount)

            .hoursUsed(usedHours)

            .hoursRemaining(remaining)

            .usagePercentage(percentage)

            .build();
    }
}