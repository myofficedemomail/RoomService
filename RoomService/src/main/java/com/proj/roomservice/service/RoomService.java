package com.proj.roomservice.service;

import java.util.List;

import com.proj.roomservice.payload.OptionData;
import com.proj.roomservice.payload.PageResponse;
import com.proj.roomservice.payload.RoomDto;
import com.proj.roomservice.payload.StudentAssignRequest;

public interface RoomService {

	RoomDto createRoom(RoomDto dto);

	RoomDto updateRoom(Long id, RoomDto dto);

	void deleteRoom(Long id);

	RoomDto getRoomById(Long id);

	PageResponse<RoomDto> getAllRooms(String status, String occupancyStatus, int page, int size);

	void enableDisableRoom(String roomNumber, String status);

	RoomDto getRoomByStudentId(String studentId);
	
	List<OptionData> getEnabledRoomOptions();
	
	RoomDto getRoomByRoomNumber(String roomNumber);


}
