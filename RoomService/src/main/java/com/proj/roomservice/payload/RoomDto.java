package com.proj.roomservice.payload;

public class RoomDto {
	
	private String roomNo;
	private Integer floor;
	private Long wardenId;
	private String status;
	private RoomFacilityDto roomFacility;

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

	public Long getWardenId() {
		return wardenId;
	}

	public void setWardenId(Long wardenId) {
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
}
