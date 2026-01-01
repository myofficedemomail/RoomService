package com.proj.roomservice.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.proj.roomservice.payload.RoomAllocationResponse;
import com.proj.roomservice.payload.RoomReplaceRequest;
import com.proj.roomservice.payload.StudentAssignRequest;
import com.proj.roomservice.service.RoomAllocationService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/allocation/rooms")
@Tag(name = "Room Allocation", description = "Room allocation APIs")
public class RoomAllocationController {

    private static final Logger log = LoggerFactory.getLogger(RoomAllocationController.class);
    private final RoomAllocationService service;

    public RoomAllocationController(RoomAllocationService service) {
        this.service = service;
    }

    @Operation(summary = "Assign student to room")
    @PostMapping("/assign")
    public ResponseEntity<RoomAllocationResponse> assign(
            @RequestBody StudentAssignRequest request) {

        log.info(" assign student");
        return ResponseEntity.ok(service.assignStudent(request));
    }

    @Operation(summary = "Remove student from room")
    @PutMapping("/remove")
    public ResponseEntity<RoomAllocationResponse> remove(
            @RequestParam String roomNumber,
            @RequestParam String studentId,
            @RequestParam String wardenId) {

        log.info("remove student");
        return ResponseEntity.ok(service.removeStudent(roomNumber, studentId,wardenId));
    }

    @Operation(summary = "Replace room for student")
    @PostMapping("/replace")
    public ResponseEntity<RoomAllocationResponse> replace(
            @RequestBody RoomReplaceRequest request) {

        log.info(" replace room");
        return ResponseEntity.ok(service.replaceRoom(request));
    }
}
