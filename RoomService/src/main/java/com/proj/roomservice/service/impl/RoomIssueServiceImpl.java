package com.proj.roomservice.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.proj.roomservice.constants.IssueStatus;
import com.proj.roomservice.entity.Room;
import com.proj.roomservice.entity.RoomIssue;
import com.proj.roomservice.entity.RoomStudentMapping;
import com.proj.roomservice.payload.RoomIssueCreateRequest;
import com.proj.roomservice.payload.RoomIssueResponse;
import com.proj.roomservice.payload.RoomIssueStatusUpdateRequest;
import com.proj.roomservice.repository.RoomIssueRepository;
import com.proj.roomservice.repository.RoomStudentMappingRepository;
import com.proj.roomservice.service.RoomIssueService;
import com.proj.roomservice.util.SequenceUtil;


@Service
@Transactional
public class RoomIssueServiceImpl implements RoomIssueService {

    private static final Logger log = LoggerFactory.getLogger(RoomIssueServiceImpl.class);

    private final RoomIssueRepository issueRepository;
    private final RoomStudentMappingRepository studentRepo;
    private final SequenceUtil sequenceUtil;

    public RoomIssueServiceImpl(RoomIssueRepository issueRepository,
                                RoomStudentMappingRepository studentRepo,
                                SequenceUtil sequenceUtil) {
        this.issueRepository = issueRepository;
        this.studentRepo = studentRepo;
        this.sequenceUtil = sequenceUtil;
    }

    @Override
    public RoomIssueResponse raiseIssue(RoomIssueCreateRequest request) {

        log.info("Raise issue request for student={}", request.getStudentId());

        RoomStudentMapping mapping = studentRepo
                .findByStudentIdAndStatus(request.getStudentId(), "Y")
                .orElseThrow(() ->
                        new IllegalArgumentException("Student is not assigned to any room"));
        Room room = mapping.getRoom();
        RoomIssue issue = new RoomIssue();
        issue.setIssueId(sequenceUtil.generateIssueId());
        issue.setStudentId(request.getStudentId());
        issue.setRoomNumber(mapping.getRoom().getRoomNumber());
        issue.setWardenId(
                request.getWardenId() != null
                        ? request.getWardenId()
                        : room.getCreatedByWardenId()
        );
        issue.setIssueType(request.getIssueType());
        issue.setDescription(request.getDescription());
        issue.setStatus(IssueStatus.OPEN.name());
        issue.setCreatedAt(LocalDateTime.now());

        log.info("Saving issue {}", issue.getIssueId());

        return map(issueRepository.save(issue));
    }

    @Override
    public RoomIssueResponse updateIssueStatus(Long issueId, RoomIssueStatusUpdateRequest request) {

        RoomIssue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new IllegalArgumentException("Issue not found"));

        issue.setStatus(request.getStatus());
        issue.setUpdatedAt(LocalDateTime.now());

        return map(issue);
    }

    @Override
    public List<RoomIssueResponse> getIssuesByStudent(String studentId) {

        return issueRepository.findByStudentId(studentId)
                .stream()
                .map(this::map)
                .collect(Collectors.toList());
    }

    @Override
    public List<RoomIssueResponse> getIssuesByWarden(String wardenId) {

        return issueRepository.findByWardenId(wardenId)
                .stream()
                .map(this::map)
                .collect(Collectors.toList());
    }

    private RoomIssueResponse map(RoomIssue issue) {

        RoomIssueResponse res = new RoomIssueResponse();
        res.setIssueId(issue.getIssueId());
        res.setStudentId(issue.getStudentId());
        res.setRoomNumber(issue.getRoomNumber());
        res.setWardenId(issue.getWardenId());
        res.setIssueType(issue.getIssueType());
        res.setDescription(issue.getDescription());
        res.setStatus(issue.getStatus());
        res.setCreatedAt(issue.getCreatedAt());
        res.setUpdatedAt(issue.getUpdatedAt());

        return res;
    }
}
