package com.proj.roomservice.service.impl;

import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.proj.roomservice.constants.RoomStatus;
import com.proj.roomservice.entity.Room;
import com.proj.roomservice.entity.RoomStudentMapping;
import com.proj.roomservice.payload.RoomAllocationResponse;
import com.proj.roomservice.payload.RoomReplaceRequest;
import com.proj.roomservice.payload.StudentAssignRequest;
import com.proj.roomservice.repository.RoomRepository;
import com.proj.roomservice.repository.RoomStudentMappingRepository;
import com.proj.roomservice.service.RoomAllocationService;

@Service
@Transactional
public class RoomAllocationServiceImpl implements RoomAllocationService {

    private static final Logger log = LoggerFactory.getLogger(RoomAllocationServiceImpl.class);

    private final RoomRepository roomRepository;
    private final RoomStudentMappingRepository studentRepo;

    public RoomAllocationServiceImpl(RoomRepository roomRepository,
                                     RoomStudentMappingRepository studentRepo) {
        this.roomRepository = roomRepository;
        this.studentRepo = studentRepo;
    }

    @Override
    public RoomAllocationResponse assignStudent(StudentAssignRequest request) {

        log.info("Assign student {} to room {} by warden {}",
                request.getStudentId(),
                request.getRoomNumber(),
                request.getWardenId());

        studentRepo.findByStudentIdAndStatus(request.getStudentId(), "Y")
                .ifPresent(m -> {
                    throw new IllegalStateException(
                            "Student " + request.getStudentId()
                                    + " is already assigned to room "
                                    + m.getRoom().getRoomNumber()
                    );
                });

        Room room = roomRepository.findByRoomNumber(request.getRoomNumber())
                .orElseThrow(() -> new IllegalArgumentException("Room not found"));

        if (!RoomStatus.ROOM_AVAILABLE.equals(room.getStatus()))
            throw new IllegalStateException("Room is disabled");

        int allocated = (int) room.getStudents().stream()
                .filter(s -> "Y".equals(s.getStatus()))
                .count();

        if (allocated >= room.getCapacity())
            throw new IllegalStateException("Room is full");

        RoomStudentMapping mapping = new RoomStudentMapping();
        mapping.setStudentId(request.getStudentId());
        mapping.setAssignedDate(LocalDateTime.now());
        mapping.setAssignedBy(request.getWardenId());
        mapping.setStatus("Y");
        mapping.setRoom(room);

        room.getStudents().add(mapping);

        return buildResponse(
                "Room assigned successfully",
                request.getStudentId(),
                room.getRoomNumber(),
                null,
                null,
                room.getCapacity(),
                allocated + 1
        );
    }

    @Override
    public RoomAllocationResponse removeStudent(String roomNumber,
                                                 String studentId,
                                                 String wardenId) {

        log.info("Remove student {} from room {} by warden {}",
                studentId, roomNumber, wardenId);

        Room room = roomRepository.findByRoomNumber(roomNumber)
                .orElseThrow(() -> new IllegalArgumentException("Room not found"));

        RoomStudentMapping mapping = room.getStudents().stream()
                .filter(s -> s.getStudentId().equals(studentId) && "Y".equals(s.getStatus()))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Student " + studentId + " is not assigned to room " + roomNumber
                        )
                );

        mapping.setStatus("N");
        mapping.setUpdatedBy(wardenId);
        mapping.setUpdatedDate(LocalDateTime.now());

        studentRepo.save(mapping);

        int allocated = (int) room.getStudents().stream()
                .filter(s -> "Y".equals(s.getStatus()))
                .count();

        return buildResponse(
                "Student removed from room successfully",
                studentId,
                roomNumber,
                null,
                null,
                room.getCapacity(),
                allocated
        );
    }

    @Override
    public RoomAllocationResponse replaceRoom(RoomReplaceRequest request) {

        log.info("Replace room student {} from {} to {} by warden {}",
                request.getStudentId(),
                request.getFromRoomNumber(),
                request.getToRoomNumber(),
                request.getWardenId());

        RoomStudentMapping current = studentRepo
                .findByStudentIdAndStatus(request.getStudentId(), "Y")
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Student " + request.getStudentId() + " is not assigned"
                        )
                );

        if (!current.getRoom().getRoomNumber().equals(request.getFromRoomNumber()))
            throw new IllegalArgumentException(
                    "Student not assigned to room " + request.getFromRoomNumber()
            );

        Room target = roomRepository.findByRoomNumber(request.getToRoomNumber())
                .orElseThrow(() -> new IllegalArgumentException("Target room not found"));

        if (!RoomStatus.ROOM_AVAILABLE.equals(target.getStatus()))
            throw new IllegalStateException("Target room is disabled");

        int allocated = (int) target.getStudents().stream()
                .filter(s -> "Y".equals(s.getStatus()))
                .count();

        if (allocated >= target.getCapacity())
            throw new IllegalStateException("Target room is full");

        current.setStatus("N");
        current.setUpdatedBy(request.getWardenId());
        current.setUpdatedDate(LocalDateTime.now());

        studentRepo.save(current);

        RoomStudentMapping newMapping = new RoomStudentMapping();
        newMapping.setStudentId(request.getStudentId());
        newMapping.setAssignedDate(LocalDateTime.now());
        newMapping.setAssignedBy(request.getWardenId());
        newMapping.setStatus("Y");
        newMapping.setRoom(target);

        target.getStudents().add(newMapping);

        return buildResponse(
                "Room replaced successfully",
                request.getStudentId(),
                null,
                request.getFromRoomNumber(),
                request.getToRoomNumber(),
                target.getCapacity(),
                allocated + 1
        );
    }

    private RoomAllocationResponse buildResponse(
            String message,
            String studentId,
            String roomNumber,
            String fromRoom,
            String toRoom,
            Integer capacity,
            Integer allocated) {

        RoomAllocationResponse res = new RoomAllocationResponse();
        res.setMessage(message);
        res.setStudentId(studentId);
        res.setRoomNumber(roomNumber);
        res.setFromRoomNumber(fromRoom);
        res.setToRoomNumber(toRoom);
        res.setCapacity(capacity);
        res.setAllocatedStudents(allocated);
        res.setAvailableBeds(capacity - allocated);
        res.setOccupancyStatus(allocated >= capacity ? "FULL" : "AVAILABLE");
        return res;
    }
}
