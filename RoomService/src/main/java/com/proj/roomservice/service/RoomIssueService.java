package com.proj.roomservice.service;

import java.util.List;

import com.proj.roomservice.payload.RoomIssueCreateRequest;
import com.proj.roomservice.payload.RoomIssueResponse;
import com.proj.roomservice.payload.RoomIssueStatusUpdateRequest;

public interface RoomIssueService {

    RoomIssueResponse raiseIssue(RoomIssueCreateRequest request);

    RoomIssueResponse updateIssueStatus(Long issueId, RoomIssueStatusUpdateRequest request);

    List<RoomIssueResponse> getIssuesByStudent(String studentId);

    List<RoomIssueResponse> getIssuesByWarden(String wardenId);
}
