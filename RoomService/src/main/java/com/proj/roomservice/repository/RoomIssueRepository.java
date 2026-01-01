package com.proj.roomservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proj.roomservice.entity.RoomIssue;

public interface RoomIssueRepository extends JpaRepository<RoomIssue, Long> {

    List<RoomIssue> findByStudentId(String studentId);

    List<RoomIssue> findByWardenId(String wardenId);
}
