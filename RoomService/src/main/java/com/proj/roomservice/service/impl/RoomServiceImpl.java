package com.proj.roomservice.service.impl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.proj.roomservice.constants.FacilityType;
import com.proj.roomservice.constants.RoomStatus;
import com.proj.roomservice.entity.Room;
import com.proj.roomservice.entity.RoomFacility;
import com.proj.roomservice.entity.RoomStudentMapping;
import com.proj.roomservice.payload.OptionData;
import com.proj.roomservice.payload.PageResponse;
import com.proj.roomservice.payload.RoomDto;
import com.proj.roomservice.payload.RoomFacilityDto;
import com.proj.roomservice.payload.StudentAssignRequest;
import com.proj.roomservice.payload.StudentDto;
import com.proj.roomservice.repository.RoomRepository;
import com.proj.roomservice.repository.RoomStudentMappingRepository;
import com.proj.roomservice.service.RoomService;

@Service
@Transactional
public class RoomServiceImpl implements RoomService {

    private static final Logger log = LoggerFactory.getLogger(RoomServiceImpl.class);

    private final RoomRepository roomRepository;
    private final RoomStudentMappingRepository studentRepo;

    public RoomServiceImpl(RoomRepository roomRepository,
                           RoomStudentMappingRepository studentRepo) {
        this.roomRepository = roomRepository;
        this.studentRepo = studentRepo;
    }

    @Override
    public RoomDto createRoom(RoomDto dto) {

        log.info("Creating room {}", dto.getRoomNo());

        if (dto.getCapacity() == null || dto.getCapacity() <= 0)
            throw new IllegalArgumentException("Invalid capacity");

        Room room = new Room();
        room.setRoomNumber(dto.getRoomNo());
        room.setFloor(dto.getFloor());
        room.setCapacity(dto.getCapacity());
        room.setCreatedByWardenId(dto.getWardenId());
        room.setStatus(RoomStatus.ROOM_AVAILABLE);
        room.setCreatedDate(LocalDate.now());
        room.setFacilities(buildFacilities(dto.getRoomFacility(), room));

        return map(roomRepository.save(room));
    }

    @Override
    public RoomDto updateRoom(Long id, RoomDto dto) {

        log.info("Updating room {}", id);

        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Room not found"));

        room.setFloor(dto.getFloor());
        room.setCapacity(dto.getCapacity());
        room.setStatus(dto.getStatus());
        room.setUpdateDate(LocalDate.now());

        room.getFacilities().clear();
        room.getFacilities().addAll(buildFacilities(dto.getRoomFacility(), room));

        return map(room);
    }

    @Override
    public void deleteRoom(Long id) {
        log.info("Deleting room {}", id);
        roomRepository.deleteById(id);
    }

    @Override
    public RoomDto getRoomById(Long id) {
        log.info("Fetching room {}", id);
        return map(roomRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Room not found")));
    }

    @Override
    public PageResponse<RoomDto> getAllRooms(String status,
                                            String occupancyStatus,
                                            int page,
                                            int size) {

        log.info("Fetching rooms status={} occupancyStatus={} page={} size={}",
                status, occupancyStatus, page, size);

        PageRequest pageable = PageRequest.of(page, size);

        Page<Room> rooms = status == null
                ? roomRepository.findAll(pageable)
                : roomRepository.findByStatus(status, pageable);

        List<RoomDto> dtoList = rooms.getContent()
                .stream()
                .map(this::map)
                .filter(dto -> occupancyStatus == null
                        || dto.getOccupancyStatus().equalsIgnoreCase(occupancyStatus))
                .toList();

        PageResponse<RoomDto> response = new PageResponse<>();
        response.setContent(dtoList);
        response.setPage(page);
        response.setSize(size);
        response.setTotalElements(dtoList.size());
        response.setTotalPages(rooms.getTotalPages());

        log.info("Returning {} rooms", dtoList.size());

        return response;
    }


    @Override
    public void enableDisableRoom(String roomNumber, String status) {

        log.info("Updating room {} status {}", roomNumber, status);

        if (!RoomStatus.ROOM_AVAILABLE.equals(status)
                && !RoomStatus.ROOM_NOT_AVAILABLE.equals(status))
            throw new IllegalArgumentException("Invalid status");

        Room room = roomRepository.findByRoomNumber(roomNumber)
                .orElseThrow(() -> new IllegalArgumentException("Room not found"));

        room.setStatus(status);
    }

	@Override
	public void assignStudent(StudentAssignRequest request) {

		log.info("Assign request received for student {} to room {}", request.getStudentId(), request.getRoomNumber());

		studentRepo.findByStudentIdAndStatus(request.getStudentId(), "Y").ifPresent(existing -> {
			String assignedRoom = existing.getRoom().getRoomNumber();
			log.warn("Student {} already assigned to room {}", request.getStudentId(), assignedRoom);
			throw new IllegalStateException(
					"Student " + request.getStudentId() + " is already assigned to room " + assignedRoom);
		});

		Room room = roomRepository.findByRoomNumber(request.getRoomNumber())
				.orElseThrow(() -> new IllegalArgumentException("Room not found"));

		long allocated = room.getStudents().stream().filter(s -> "Y".equals(s.getStatus())).count();

		if (allocated >= room.getCapacity()) {
			log.warn("Room {} is full", room.getRoomNumber());
			throw new IllegalStateException("Room is full");
		}

		RoomStudentMapping mapping = new RoomStudentMapping();
		mapping.setStudentId(request.getStudentId());
		mapping.setAssignedDate(LocalDate.now());
		mapping.setStatus("Y");
		mapping.setRoom(room);

		room.getStudents().add(mapping);

		log.info("Student {} successfully assigned to room {}", request.getStudentId(), room.getRoomNumber());
	}

    @Override
    public void removeStudent(String roomNumber, Long studentId) {

        log.info("Removing student {} from room {}", studentId, roomNumber);

        Room room = roomRepository.findByRoomNumber(roomNumber)
                .orElseThrow(() -> new IllegalArgumentException("Room not found"));

        RoomStudentMapping m = room.getStudents().stream()
                .filter(s -> s.getStudentId().equals(studentId) && "Y".equals(s.getStatus()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Student not assigned"));

        m.setStatus("N");
        studentRepo.save(m);
    }

    @Override
    public RoomDto getRoomByStudentId(Long studentId) {

        log.info("Fetching room for student {}", studentId);

        return map(
                studentRepo.findByStudentIdAndStatus(studentId, "Y")
                        .orElseThrow(() -> new IllegalArgumentException("Student not assigned"))
                        .getRoom()
        );
    }

    private List<RoomFacility> buildFacilities(RoomFacilityDto dto, Room room) {

        List<RoomFacility> list = new ArrayList<>();
        if (dto == null) return list;

        add(list, FacilityType.FAN, dto.getNoOfFan(), room);
        add(list, FacilityType.BULB, dto.getNoOfBulb(), room);
        add(list, FacilityType.BED, dto.getNoOfBeds(), room);
        add(list, FacilityType.CHAIR, dto.getNoOfChairs(), room);
        add(list, FacilityType.TABLE, dto.getNoOfTables(), room);

        return list;
    }

    private void add(List<RoomFacility> list, FacilityType type, Integer qty, Room room) {
        if (qty != null && qty > 0) {
            RoomFacility f = new RoomFacility();
            f.setFacilityType(type);
            f.setQuantity(qty);
            f.setRoom(room);
            list.add(f);
        }
    }

    private RoomDto map(Room room) {

        RoomDto dto = new RoomDto();
        dto.setRoomNo(room.getRoomNumber());
        dto.setFloor(room.getFloor());
        dto.setCapacity(room.getCapacity());
        dto.setWardenId(room.getCreatedByWardenId());
        dto.setStatus(room.getStatus());
        dto.setOccupancyStatus(getOccupancyStatus(room));
        dto.setRoomFacility(mapFacilities(room.getFacilities()));
        dto.setStudents(mapStudents(room.getStudents()));
        return dto;
    }

    private String getOccupancyStatus(Room room) {

        long allocated = room.getStudents().stream()
                .filter(s -> "Y".equals(s.getStatus()))
                .count();

        return allocated >= room.getCapacity() ? "FULL" : "AVAILABLE";
    }

    private RoomFacilityDto mapFacilities(List<RoomFacility> list) {

        if (list == null || list.isEmpty()) return null;

        RoomFacilityDto dto = new RoomFacilityDto();

        for (RoomFacility f : list) {
            switch (f.getFacilityType()) {
                case FAN -> dto.setNoOfFan(f.getQuantity());
                case BULB -> dto.setNoOfBulb(f.getQuantity());
                case BED -> dto.setNoOfBeds(f.getQuantity());
                case CHAIR -> dto.setNoOfChairs(f.getQuantity());
                case TABLE -> dto.setNoOfTables(f.getQuantity());
            }
        }
        return dto;
    }

    private List<StudentDto> mapStudents(List<RoomStudentMapping> list) {

        List<StudentDto> dtoList = new ArrayList<>();
        if (list == null) return dtoList;

        for (RoomStudentMapping s : list) {
            if ("Y".equals(s.getStatus())) {
                StudentDto d = new StudentDto();
                d.setStudentId(s.getStudentId());
                d.setAssignedDate(s.getAssignedDate());
                d.setStatus(s.getStatus());
                dtoList.add(d);
            }
        }
        return dtoList;
    }
    
    @Override
    public List<OptionData> getEnabledRoomOptions() {

        log.info("Fetching enabled room options");

        List<Room> rooms = roomRepository.findByStatus("Y");

        List<OptionData> options = new ArrayList<>();

        for (Room room : rooms) {
            options.add(
                    new OptionData(
                            room.getRoomNumber(),
                            room.getRoomNumber()
                    )
            );
        }

        log.info("Returning {} enabled rooms", options.size());

        return options;
    }

}
