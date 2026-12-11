package com.workafella.visitor;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VisitorPassRepository
        extends JpaRepository<VisitorPass, Long> {

    List<VisitorPass> findByCompanyId(
            Long companyId
    );

    long countByStatus(
            VisitorStatus status
    );

    List<VisitorPass> findByStatus(
            VisitorStatus status
    );
}