package com.proj.roomservice.payload;

public class RoomIssueCreateRequest {

	private String studentId;
	private String wardenId;
	private String issueType;
	private String description;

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

	public String getIssueType() {
		return issueType;
	}

	public void setIssueType(String issueType) {
		this.issueType = issueType;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
}
