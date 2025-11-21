package com.examduty.repository;

import com.examduty.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
    Optional<Room> findByRoomNo(String roomNo);
    boolean existsByRoomNo(String roomNo);
}

