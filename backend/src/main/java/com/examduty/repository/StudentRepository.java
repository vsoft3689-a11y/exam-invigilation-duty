package com.examduty.repository;

import com.examduty.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByRno(String rno);
    Optional<Student> findByEmail(String email);
    Optional<Student> findByHallticket(String hallticket);
    List<Student> findByBranchAndYearAndSemAndIsDropout(String branch, Integer year, Integer sem, Boolean isDropout);
    List<Student> findByHallticketBetweenAndBranchAndYearAndSemAndIsDropout(String fromHallticket, String toHallticket, String branch, Integer year, Integer sem, Boolean isDropout);
    List<Student> findByIdIn(List<Long> ids);
    boolean existsByRno(String rno);
    boolean existsByEmail(String email);
    boolean existsByHallticket(String hallticket);
}

