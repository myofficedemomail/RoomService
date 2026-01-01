package com.proj.roomservice.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.proj.roomservice.payload.RoomIssueCreateRequest;
import com.proj.roomservice.payload.RoomIssueResponse;
import com.proj.roomservice.payload.RoomIssueStatusUpdateRequest;
import com.proj.roomservice.service.RoomIssueService;

@RestController
@RequestMapping("/room-issues")
public class RoomIssueController {

    private final RoomIssueService service;

    public RoomIssueController(RoomIssueService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<RoomIssueResponse> raiseIssue(
            @RequestBody RoomIssueCreateRequest request) {
        return ResponseEntity.ok(service.raiseIssue(request));
    }

    @PutMapping("/{issueId}/status")
    public ResponseEntity<RoomIssueResponse> updateStatus(
            @PathVariable Long issueId,
            @RequestBody RoomIssueStatusUpdateRequest request) {
        return ResponseEntity.ok(service.updateIssueStatus(issueId, request));
    }

    @GetMapping("/student")
    public ResponseEntity<List<RoomIssueResponse>> getByStudent(
            @RequestParam String studentId) {
        return ResponseEntity.ok(service.getIssuesByStudent(studentId));
    }

    @GetMapping("/warden")
    public ResponseEntity<List<RoomIssueResponse>> getByWarden(
            @RequestParam String wardenId) {
        return ResponseEntity.ok(service.getIssuesByWarden(wardenId));
    }
}
