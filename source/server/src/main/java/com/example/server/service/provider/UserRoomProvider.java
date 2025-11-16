package com.example.server.service.provider;

import com.example.server.entity.RoomEntity;
import com.example.server.entity.UserEntity;
import com.example.server.entity.UserRoom;
import com.example.server.repository.UserRoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class UserRoomProvider {
    private final UserRoomRepository userRoomRepository;
    private final UserProvider userProvider;

    public List<UserRoom> getByRoom(RoomEntity room){
        return userRoomRepository.findByRoom(room);
    }

    public Page<UserRoom> getByUser(Pageable pageable) {
        UserEntity user = userProvider.getByAuthentication();
        return userRoomRepository.findByUser(user, pageable);
    }
}
