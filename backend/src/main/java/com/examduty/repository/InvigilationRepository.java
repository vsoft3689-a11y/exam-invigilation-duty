package com.examduty.repository;

import com.examduty.entity.Invigilation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InvigilationRepository extends JpaRepository<Invigilation, Long> {
    List<Invigilation> findByFacultyId(Long facultyId);
    List<Invigilation> findByRoomId(Long roomId);
}

