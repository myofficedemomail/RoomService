package com.proj.roomservice.payload;

public class RoomAllocationResponse {

	private String message;
	private String studentId;

	private String roomNumber;
	private String fromRoomNumber;
	private String toRoomNumber;

	private Integer capacity;
	private Integer allocatedStudents;
	private Integer availableBeds;
	private String occupancyStatus;

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getStudentId() {
		return studentId;
	}

	public void setStudentId(String studentId) {
		this.studentId = studentId;
	}

	public String getRoomNumber() {
		return roomNumber;
	}

	public void setRoomNumber(String roomNumber) {
		this.roomNumber = roomNumber;
	}

	public String getFromRoomNumber() {
		return fromRoomNumber;
	}

	public void setFromRoomNumber(String fromRoomNumber) {
		this.fromRoomNumber = fromRoomNumber;
	}

	public String getToRoomNumber() {
		return toRoomNumber;
	}

	public void setToRoomNumber(String toRoomNumber) {
		this.toRoomNumber = toRoomNumber;
	}

	public Integer getCapacity() {
		return capacity;
	}

	public void setCapacity(Integer capacity) {
		this.capacity = capacity;
	}

	public Integer getAllocatedStudents() {
		return allocatedStudents;
	}

	public void setAllocatedStudents(Integer allocatedStudents) {
		this.allocatedStudents = allocatedStudents;
	}

	public Integer getAvailableBeds() {
		return availableBeds;
	}

	public void setAvailableBeds(Integer availableBeds) {
		this.availableBeds = availableBeds;
	}

	public String getOccupancyStatus() {
		return occupancyStatus;
	}

	public void setOccupancyStatus(String occupancyStatus) {
		this.occupancyStatus = occupancyStatus;
	}
}
