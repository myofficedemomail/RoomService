package com.proj.roomservice.payload;

public class RoomReplaceRequest {

    private String studentId;
    private String fromRoomNumber;
    private String toRoomNumber;
    private String wardenId;

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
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

	public String getWardenId() {
		return wardenId;
	}

	public void setWardenId(String wardenId) {
		this.wardenId = wardenId;
	}
}
