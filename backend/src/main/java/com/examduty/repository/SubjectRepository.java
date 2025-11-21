package com.examduty.repository;

import com.examduty.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Long> {
    Optional<Subject> findByCode(String code);
    List<Subject> findByBranchAndYearAndSem(String branch, Integer year, Integer sem);
    boolean existsByCode(String code);
}

