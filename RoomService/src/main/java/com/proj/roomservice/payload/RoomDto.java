package com.proj.roomservice.payload;

import java.util.List;

public class RoomDto {

	private String roomNo;
	private Integer floor;
	private String wardenId;
	private String status;
	private RoomFacilityDto roomFacility;
	private Integer capacity;
	private String occupancyStatus;
	private List<StudentDto> students;

	public String getRoomNo() {
		return roomNo;
	}

	public void setRoomNo(String roomNo) {
		this.roomNo = roomNo;
	}

	public Integer getFloor() {
		return floor;
	}

	public void setFloor(Integer floor) {
		this.floor = floor;
	}

	public String getWardenId() {
		return wardenId;
	}

	public void setWardenId(String wardenId) {
		this.wardenId = wardenId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public RoomFacilityDto getRoomFacility() {
		return roomFacility;
	}

	public void setRoomFacility(RoomFacilityDto roomFacility) {
		this.roomFacility = roomFacility;
	}

	public Integer getCapacity() {
		return capacity;
	}

	public void setCapacity(Integer capacity) {
		this.capacity = capacity;
	}

	public List<StudentDto> getStudents() {
		return students;
	}

	public void setStudents(List<StudentDto> students) {
		this.students = students;
	}

	public String getOccupancyStatus() {
		return occupancyStatus;
	}

	public void setOccupancyStatus(String occupancyStatus) {
		this.occupancyStatus = occupancyStatus;
	}

}
