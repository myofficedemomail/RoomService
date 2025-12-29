package com.proj.roomservice.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proj.roomservice.entity.RoomStudentMapping;

public interface RoomStudentMappingRepository
        extends JpaRepository<RoomStudentMapping, Long> {

    Optional<RoomStudentMapping> findByStudentIdAndStatus(Long studentId, String status);
}
