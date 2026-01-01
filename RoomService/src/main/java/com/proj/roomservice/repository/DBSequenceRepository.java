package com.proj.roomservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proj.roomservice.entity.DBSequence;

public interface DBSequenceRepository extends JpaRepository<DBSequence, String> {
}
