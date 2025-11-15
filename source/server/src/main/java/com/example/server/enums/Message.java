package com.example.server.enums;

import lombok.Getter;

@Getter
public enum Message {
    CREATE_SUCCESS("Tạo mới thành công"),
    LOGOUT_SUCCESS("Đăng xuất thành công"),
    CHANGE_PASSWORD_SUCCESS("Đổi mật khẩu thành công"),
    LOCK_USER_SUCCESS("Khóa người dùng thành công"),
    UNLOCK_USER_SUCCESS("Mở khóa người dùng thành công"),
    GET_SUCCESS("Lấy thông tin thành công"),
    REMOVE_USER_SUCCESS("Xóa người dùng khỏi nhóm chat thành công"),
    INVITE_SUCCESS("Mời người dùng tham gia thành công"),
    RESPONSE_SUCCESS("Phản hồi thành công"),
    LEAVE_SUCCESS("Rời nhóm thành công")
    ;

    private String message;
    Message(String s) {
        this.message = s;
    }
}
