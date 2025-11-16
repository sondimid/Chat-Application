package com.example.server.mapper;

import com.example.server.DTOs.request.LoginUserReq;
import com.example.server.DTOs.response.LastMessageResponse;
import com.example.server.DTOs.response.SummaryUserResponse;
import com.example.server.DTOs.response.UserResponse;
import com.example.server.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserEntity toUserEntity(LoginUserReq loginUserReq);

    UserResponse toUserResponse(UserEntity userEntity);

    List<UserResponse> toUserResponseList(List<UserEntity> userEntities);

    List<SummaryUserResponse> toSummaryUserResponseList(List<UserEntity> userEntities);

    @Mapping(target = "senderId", source = "id")
    @Mapping(target = "senderName", source = "username")
    @Mapping(target = "senderAvatar", source = "avatarUrl")
    LastMessageResponse toLastMessageResponse(UserEntity userEntity);
}
