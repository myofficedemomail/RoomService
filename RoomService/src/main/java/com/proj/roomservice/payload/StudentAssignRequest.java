package com.proj.roomservice.payload;

public class StudentAssignRequest {

    private String roomNumber;
    private String studentId;
    private String wardenId;

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

	public String getWardenId() {
		return wardenId;
	}

	public void setWardenId(String wardenId) {
		this.wardenId = wardenId;
	}
}
