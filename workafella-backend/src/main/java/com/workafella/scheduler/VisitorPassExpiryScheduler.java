package com.workafella.scheduler;

import com.workafella.visitor.VisitorPass;
import com.workafella.visitor.VisitorPassRepository;
import com.workafella.visitor.VisitorStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
public class VisitorPassExpiryScheduler {

    private final VisitorPassRepository
            visitorPassRepository;

    @Scheduled(fixedRate = 60000)
    public void expireVisitorPasses() {

        List<VisitorPass> activePasses =
                visitorPassRepository.findByStatus(
                        VisitorStatus.ACTIVE
                );

        LocalDate today =
                LocalDate.now();

        for (VisitorPass pass : activePasses) {

            if (
                    pass.getVisitDate()
                            .isBefore(today)
            ) {

                pass.setStatus(
                        VisitorStatus.EXPIRED
                );

                visitorPassRepository.save(
                        pass
                );

                System.out.println(
                        "Visitor Pass Expired: "
                                + pass.getVisitorCode()
                );
            }
        }
    }
}