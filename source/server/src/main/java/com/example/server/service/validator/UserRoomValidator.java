package com.example.server.service.validator;

import com.example.server.entity.UserEntity;
import com.example.server.exception.AppException;
import com.example.server.exception.ErrorCode;
import com.example.server.repository.UserRoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserRoomValidator {
    private final UserRoomRepository userRoomRepository;

    public void validateUserInRoom(Long roomId, UserEntity user){
        if(!userRoomRepository.existsByRoom_IdAndUser(roomId, user)){
            throw new AppException(ErrorCode.USER_NOT_IN_ROOM);
        }
    }
}
