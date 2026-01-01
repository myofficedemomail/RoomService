package com.proj.roomservice.service;

import com.proj.roomservice.payload.RoomAllocationResponse;
import com.proj.roomservice.payload.RoomReplaceRequest;
import com.proj.roomservice.payload.StudentAssignRequest;

public interface RoomAllocationService {
	
    RoomAllocationResponse assignStudent(StudentAssignRequest request);

    RoomAllocationResponse removeStudent(String roomNumber, String studentId,String wardenId);

    RoomAllocationResponse replaceRoom(RoomReplaceRequest request);

}
