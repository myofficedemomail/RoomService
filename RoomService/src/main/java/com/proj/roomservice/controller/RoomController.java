package com.proj.roomservice.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.proj.roomservice.payload.OptionData;
import com.proj.roomservice.payload.PageResponse;
import com.proj.roomservice.payload.RoomDto;
import com.proj.roomservice.payload.StudentAssignRequest;
import com.proj.roomservice.service.RoomService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/rooms")
@Tag(name = "Room APIs", description = "Room management and allocation APIs")
public class RoomController {

    private static final Logger log = LoggerFactory.getLogger(RoomController.class);

    private final RoomService service;

    public RoomController(RoomService service) {
        this.service = service;
    }

    @Operation(summary = "Create room")
    @PostMapping
    public ResponseEntity<RoomDto> create(@RequestBody RoomDto dto) {
        log.info("API create room");
        return ResponseEntity.ok(service.createRoom(dto));
    }

    @Operation(summary = "Get room by id")
    @GetMapping("/{id}")
    public ResponseEntity<RoomDto> get(@PathVariable Long id) {
        log.info("API get room {}", id);
        return ResponseEntity.ok(service.getRoomById(id));
    }

    @Operation(summary = "Get all rooms with pagination , occupancyStatus and status filter")
    @GetMapping
    public ResponseEntity<PageResponse<RoomDto>> getAll(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String occupancyStatus,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        log.info("API getAll rooms");

        return ResponseEntity.ok(
                service.getAllRooms(status, occupancyStatus, page, size)
        );
    }

    @Operation(summary = "Update room")
    @PutMapping("/{id}")
    public ResponseEntity<RoomDto> update(
            @PathVariable Long id,
            @RequestBody RoomDto dto) {
        log.info("API update room {}", id);
        return ResponseEntity.ok(service.updateRoom(id, dto));
    }

    @Operation(summary = "Delete room")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("API delete room {}", id);
        service.deleteRoom(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Enable or disable room")
    @PutMapping("/status")
    public ResponseEntity<String> status(
            @RequestParam String roomNumber,
            @RequestParam String status) {
        log.info("API update status");
        service.enableDisableRoom(roomNumber, status);
        return ResponseEntity.ok("Status updated");
    }

    @Operation(summary = "Assign student to room")
    @PostMapping("/assign-student")
    public ResponseEntity<String> assign(@RequestBody StudentAssignRequest r) {
        log.info("API assign student");
        service.assignStudent(r);
        return ResponseEntity.ok("Student assigned");
    }

    @Operation(summary = "Remove student from room")
    @DeleteMapping("/remove-student")
    public ResponseEntity<String> remove(
            @RequestParam String roomNumber,
            @RequestParam Long studentId) {
        log.info("API remove student");
        service.removeStudent(roomNumber, studentId);
        return ResponseEntity.ok("Student removed");
    }

    @Operation(summary = "Get room by student id")
    @GetMapping("/by-student/{studentId}")
    public ResponseEntity<RoomDto> getByStudent(@PathVariable Long studentId) {
        log.info("API get room by student");
        return ResponseEntity.ok(service.getRoomByStudentId(studentId));
    }
    
    @Operation(summary = "Get enabled room numbers for dropdown")
    @GetMapping("/options")
    public ResponseEntity<List<OptionData>> getEnabledRoomOptions() {

        log.info("API get enabled room options");

        return ResponseEntity.ok(
                service.getEnabledRoomOptions()
        );
    }

}
