package com.examduty.service;

import com.examduty.entity.Room;
import com.examduty.exception.ResourceAlreadyExistsException;
import com.examduty.exception.ResourceNotFoundException;
import com.examduty.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {
    
    @Autowired
    private RoomRepository roomRepository;
    
    public Room addRoom(Room room) {
        if (roomRepository.existsByRoomNo(room.getRoomNo())) {
            throw new ResourceAlreadyExistsException("Room with number " + room.getRoomNo() + " already exists");
        }
        return roomRepository.save(room);
    }
    
    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }
    
    public Room getRoomById(Long id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with id: " + id));
    }
    
    public void deleteRoom(Long id) {
        Room room = getRoomById(id);
        roomRepository.delete(room);
    }
}

