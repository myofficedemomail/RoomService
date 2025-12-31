package com.proj.roomservice.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proj.roomservice.entity.RoomStudentMapping;

public interface RoomStudentMappingRepository extends JpaRepository<RoomStudentMapping, String> {

	Optional<RoomStudentMapping> findByStudentIdAndStatus(String studentId, String status);
}
