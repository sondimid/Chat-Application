package com.example.server.service.validator;

import com.example.server.entity.RoomEntity;
import com.example.server.exception.AppException;
import com.example.server.exception.ErrorCode;
import com.example.server.repository.RoomRepository;
import com.example.server.service.provider.UserRoomProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RoomValidator {
    private final RoomRepository roomRepository;
    private final UserRoomProvider userRoomProvider;

    public void validateUserInRoom(RoomEntity room, Long  userId) {
        if(userRoomProvider.getByRoom(room).stream().anyMatch(userRoom -> userRoom.getUser().getId().equals(userId))) {
            return;
        }
        throw new AppException(ErrorCode.USER_NOT_IN_ROOM);
    }

    public void validateUserNotInRoom(RoomEntity room, Long  userId) {
        if(userRoomProvider.getByRoom(room).stream().anyMatch(userRoom -> userRoom.getUser().getId().equals(userId))){
            throw new AppException(ErrorCode.USER_ALREADY_IN_ROOM);
        }

    }

}
