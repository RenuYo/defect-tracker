package com.defect.defect_tracker.repository;

import com.defect.defect_tracker.entity.Severity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Marks this interface as a Spring Data repository

public interface SeverityRepository extends JpaRepository<Severity, Long> {

}
