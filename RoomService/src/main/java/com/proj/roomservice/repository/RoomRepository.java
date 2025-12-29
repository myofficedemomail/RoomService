package com.proj.roomservice.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.proj.roomservice.entity.Room;

public interface RoomRepository extends JpaRepository<Room, Long> {

	Optional<Room> findByRoomNumber(String roomNumber);

	Page<Room> findByStatus(String status, Pageable pageable);
	
	List<Room> findByStatus(String status);

}
