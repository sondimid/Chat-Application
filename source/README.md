# MODULE SERVER

> 📘 _Backend của ứng dụng Chat App xây dựng bằng Java Spring Boot, cung cấp REST API và WebSocket cho real-time messaging._

---

## 🎯 MỤC TIÊU

Server chịu trách nhiệm:

- Xử lý xác thực và phân quyền người dùng (JWT)
- Quản lý tin nhắn real-time qua WebSocket
- Lưu trữ và truy xuất dữ liệu từ PostgreSQL
- Cache dữ liệu với Redis để tối ưu hiệu năng
- Quản lý phòng chat và danh sách người dùng online

---

## ⚙️ CÔNG NGHỆ SỬ DỤNG

| Thành phần            | Công nghệ                                          |
| --------------------- | -------------------------------------------------- |
| Ngôn ngữ              | Java 17                                            |
| Framework             | Spring Boot 3.5.4                                  |
| Database              | PostgreSQL                                         |
| Cache                 | Redis (Spring Data Redis)                          |
| WebSocket             | Spring WebSocket                                   |
| Security              | Spring Security 6.x + OAuth2 Resource Server (JWT) |
| Web / API             | Spring Web (REST API)                              |
| Build Tool            | Maven 3.11.x                                       |
| Mapping               | MapStruct 1.6.3                                    |
| Boilerplate Reduction | Lombok 1.18.32                                     |
| Email Service         | Spring Boot Mail                                   |
| Validation            | Jakarta Validation API 3.0.2                       |
| Testing               | Spring Boot Test + Spring Security Test            |

---

## 🚀 HƯỚNG DẪN CHẠY

### Yêu cầu hệ thống

- Java 17+
- Maven 3.9+
- Docker & Docker Compose

### Chạy local (không dùng Docker)

```bash
# Cài đặt dependencies
mvn clean install

# Khởi động Redis bằng Docker
docker-compose up -d postgres redis

# Chạy ứng dụng
mvn spring-boot:run
```

Server chạy tại: `http://localhost:8080`

WebSocket endpoint: `ws://localhost:8080/ws`

---

## 🔗 API ENDPOINTS

### Admin

| Endpoint                 | Method | Input  | Output                                                              |
| ------------------------ | ------ | ------ | ------------------------------------------------------------------- |
| `/api/admin/{id}/lock`   | PUT    | `{id}` | `{"status": 202, "message": "LOCK_USER_SUCCESS", "data": null}`     |
| `/api/admin/{id}/unlock` | PUT    | `{id}` | `{"status": 202, "message": "UNLOCK_USER_SUCCESS", "data": null}`   |
| `/api/admin/all`         | GET    | —      | `{"status": 202, "message": "GET_SUCCESS", "data": [user objects]}` |

### Invitation

| Endpoint                            | Method | Input                                                             | Output                                                                          |
| ----------------------------------- | ------ | ----------------------------------------------------------------- | ------------------------------------------------------------------------------- |
| `/api/invitation/invite`            | POST   | `{"roomId": "long", "invitedUserId": "long", ...}`                | `{"status": 202, "message": "INVITE_SUCCESS", "data": invitation object}`       |
| `/api/invitation/respond`           | POST   | `{"invitationId": "long", "action": "ACCEPT/REJECT", ...}`        | `{"status": 202, "message": "RESPONSE_SUCCESS", "data": invitation object}`     |
| `/api/invitation/user/receiver/all` | GET    | Query: page=0 (Integer, default 0), size=10 (Integer, default 10) | `{"status": 200, "message": "GET_SUCCESS", "data": [paged invitation objects]}` |
| `/api/invitation/user/sender/all`   | GET    | Query: page=0 (Integer, default 0), size=10 (Integer, default 10) | `{"status": 200, "message": "GET_SUCCESS", "data": [paged invitation objects]}` |

### JoinRequest

| Endpoint                              | Method | Input                                                             | Output                                                                           |
| ------------------------------------- | ------ | ----------------------------------------------------------------- | -------------------------------------------------------------------------------- |
| `/api/join-request/request`           | POST   | `{"roomId": "long", "message": "string", ...}`                    | `{"status": 201, "message": "CREATE_SUCCESS", "data": joinRequest object}`       |
| `/api/join-request/respond`           | POST   | `{"id": "long", "action": "ACCEPT/REJECT", ...}`                  | `{"status": 202, "message": "RESPONSE_SUCCESS", "data": joinRequest object}`     |
| `/api/join-request/user/sender/all`   | GET    | Query: page=0 (Integer, default 0), size=10 (Integer, default 10) | `{"status": 200, "message": "GET_SUCCESS", "data": [paged joinRequest objects]}` |
| `/api/join-request/user/{idRoom}/all` | GET    | `{idRoom}`                                                        | `{"status": 200, "message": "GET_SUCCESS", "data": [paged joinRequest objects]}` |

### Users

| Endpoint                  | Method | Input                                                                  | Output                                                                                        |
| ------------------------- | ------ | ---------------------------------------------------------------------- | --------------------------------------------------------------------------------------------- |
| `/api/user/register`      | POST   | `{"username": "string", "email": "string", "password": "string", ...}` | `{"status": 201, "message": "CREATE_SUCCESS", "data": user object}`                           |
| `/api/user/login`         | POST   | `{"email": "string", "password": "string"}`                            | `{"status": 201, "message": "CREATE_SUCCESS", "data": {"token": "jwt_token", "user": {...}}}` |
| `/api/user/logout`        | DELETE | —                                                                      | `{"status": 200, "message": "GET_SUCCESS", "data": "USER"}`                                   |
| `/api/user/admin`         | GET    | —                                                                      | `{"status": 200, "message": "GET_SUCCESS", "data": "ADMIN"}`                                  |
| `/api/user/password`      | PUT    | `{"oldPassword": "string", "newPassword": "string", ...}`              | `{"status": 202, "message": "CREATE_SUCCESS", "data": null}`                                  |
| `/api/user/refresh-token` | POST   | —                                                                      | `{"status": 201, "message": "CREATE_SUCCESS", "data": {"token": "jwt_token"}}`                |

### Messages

| Endpoint    | Method     | Input                                          | Output                                 |
| ----------- | ---------- | ---------------------------------------------- | -------------------------------------- |
| `/app/room` | STOMP SEND | `{"roomId": "long", "content": "string", ...}` | Message broadcast to `/topic/{roomId}` |

### Room

| Endpoint                             | Method | Input                                                             | Output                                                                    |
| ------------------------------------ | ------ | ----------------------------------------------------------------- | ------------------------------------------------------------------------- |
| `/app/room`                          | POST   | `{"name": "string", "description": "string", ...}`                | `{"status": 201, "message": "CREATE_SUCCESS", "data": room object}`       |
| `/api/room/{roomId}/member/{userId}` | DELETE | Path: `{roomId}`, `{userId}`                                      | `{"status": 202, "message": "REMOVE_USER_SUCCESS", "data": room object}`  |
| `/api/room/{roomId}/member`          | DELETE | Path: `{roomId}`                                                  | `{"status": 202, "message": "LEAVE_SUCCESS", "data": "LEAVE_SUCCESS"}`    |
| `/api/room/member/all`               | GET    | Query: page=0 (Integer, default 0), size=10 (Integer, default 10) | `{"status": 200, "message": "GET_SUCCESS", "data": [paged room objects]}` |

### Role

| Endpoint    | Method | Input                                               | Output                                                              |
| ----------- | ------ | --------------------------------------------------- | ------------------------------------------------------------------- |
| `/api/role` | POST   | `{"name": "string", "permissions": [strings], ...}` | `{"status": 201, "message": "CREATE_SUCCESS", "data": role object}` |

### WebSocket

| Destination            | Description                          |
| ---------------------- | ------------------------------------ |
| `/app/chat.send`       | Gửi tin nhắn real-time               |
| `/topic/room.{roomId}` | Subscribe để nhận tin nhắn của phòng |
| `/topic/user.{userId}` | Subscribe để nhận thông báo cá nhân  |
| `/app/chat.typing`     | Thông báo đang nhập                  |

---

## 📦 CẤU TRÚC PROJECT

```
server
 ┣ src
 ┃ ┣ main
 ┃ ┃ ┣ java
 ┃ ┃ ┃ ┗ com
 ┃ ┃ ┃ ┃ ┗ example
 ┃ ┃ ┃ ┃ ┃ ┗ server
 ┃ ┃ ┃ ┃ ┃ ┃ ┣ config
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ WebSocketConfig
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ HandleCommand
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ ConnectHandler.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ DisconnectHandler.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ Handler.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ PublishHandler.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ SendHandler.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┗ SubscribeHandler.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ AuthHandShake.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ ChannelInterceptorCustom.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┗ WebSocketConfig.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ AppInitConfig.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ CustomAuthenticationEntryPoint.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ CustomJwtAuthorityConverter.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ CustomTokenResolver.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ RoomSecurity.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ SecurityConfig.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┗ WebConfig.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┣ controller
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ AdminController.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ InvitationController.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ JoinRequestController.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ MessageController.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ RoleController.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ RoomController.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┗ UserController.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┣ DTOs
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ request
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ ChangePasswordUserReq.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ CreateImageReq.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ CreateInvitationReq.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ CreateJoinRequestReq.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ CreateMessageReq.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ CreatePermissionReq.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ CreateRoleReq.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ CreateRoomReq.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ CreateUserReq.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ LoginUserReq.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ ResponseInvitationReq.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ ResponseJoinRequestReq.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ UpdatePermissionReq.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┗ UpdateRoleReq.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┗ response
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ InvitationResponse.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ JoinRequestResponse.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ MessageResponse.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ PermissionResponse.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ Response.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ ResponseUtil.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ RoleResponse.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ RoomResponse.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ SummaryRoomResponse.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ SummaryUserResponse.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ TokenResponse.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┗ UserResponse.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┣ entity
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ BaseEntity.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ InvitationEntity.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ JoinRequestEntity.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ MessageEntity.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ PermissionEntity.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ RoleEntity.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ RoomEntity.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ UserEntity.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┗ UserRoom.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┣ enums
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ Message.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ MessageType.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ Permission.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ RequestStatus.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ Role.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ Status.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┗ TokenType.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┣ exception
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ AppException.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ ErrorCode.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ GlobalExceptionHandler.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┗ ResourceNotFoundException.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┣ mapper
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ InvitationMapper.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ JoinRequestMapper.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ MessageMapper.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ PermissionMapper.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ RoleMapper.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ RoomMapper.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┗ UserMapper.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┣ repository
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ InvitationRepository.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ JoinRequestRepository.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ MessageRepository.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ PermissionRepository.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ RoleRepository.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ RoomRepository.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ UserRepository.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┗ UserRoomRepository.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┣ service
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ Impl
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┗ UserServiceImpl.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┗ UserService.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┣ utils
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┣ cookieutils
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┗ CookieUtils.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┗ userutils
 ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┃ ┗ UserUtils.java
 ┃ ┃ ┃ ┃ ┃ ┃ ┗ ServerApplication.java
 ┃ ┃ ┗ resources
 ┃ ┃ ┃ ┗ application.yml
 ┃ ┗ test
 ┃ ┃ ┗ java
 ┃ ┃ ┃ ┗ com
 ┃ ┃ ┃ ┃ ┗ example
 ┃ ┃ ┃ ┃ ┃ ┗ server
 ┃ ┃ ┃ ┃ ┃ ┃ ┗ ServerApplicationTests.java
 ┣ pom.xml
 ┗ README.md
```
---

## 🔧 CONFIGURATION

### application.yml

```yaml
spring:
  application:
    name: base-backend
  datasource:
    driver-class-name: org.postgresql.Driver
    username: postgres
    password: 123456789a
    url: jdbc:postgresql://localhost:5432/postgres
  jpa:
    hibernate:
      ddl-auto: none
    show-sql: true
  data:
    redis:
      host: localhost
      port: 6379

jwt:
  secret: "47330373ad89e21b58375047130355c91d1a106f55d5e6108f98bc5135193367"
  refresh: "a2c3f5d7e8b9a1c2d3e4f5a6b7c8d9e0f1a2c3d4e5f6a7b8c8d9e0f1a2c3d4e5"

api:
  prefix: "/api/v1"

cloudinary:
  cloud-name: "dxzeuksta"
  api-key: "128227943894129"
  api-secret: "3ZkTY6d9mB0RKYwSOwrFThHN6k0"

logging:
  level:
    org.springframework.security: DEBUG
    org.springframework.security.oauth2: DEBUG
    org.springframework.security.web.access: DEBUG
    org.springframework.security.web.authentication: DEBUG
    org.springframework.security.authentication: DEBUG
    org.springframework.security.messaging.web.socket: DEBUG
    org.springframework.web.socket.server: DEBUG
```

---

## 🧪 TEST

### Test registration

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"testuser","email":"test@example.com","password":"password123"}'
```

### Test WebSocket connection

```javascript
const socket = new SockJS("http://localhost:8080/ws");
const stompClient = Stomp.over(socket);

stompClient.connect({}, function (frame) {
  console.log("Connected: " + frame);
  stompClient.subscribe("/topic/room.123", function (message) {
    console.log(JSON.parse(message.body));
  });
});
```

### Chạy unit tests

```bash
mvn test
```

---

## 📊 DATABASE SCHEMA

```sql
-- 1. Permissions Table: Quản lý quyền hạn
create table public.permissions
(
    created_at  timestamp(6),
    id          bigint generated by default as identity primary key,
    updated_at  timestamp(6),
    description varchar(255),
    name        varchar(255) not null unique
);
alter table public.permissions owner to postgres;

-- 2. Roles Table: Quản lý vai trò người dùng
create table public.roles
(
    created_at  timestamp(6),
    id          bigint generated by default as identity primary key,
    updated_at  timestamp(6),
    description varchar(255),
    name        varchar(255) not null
);
alter table public.roles owner to postgres;

-- 3. Role_Permission Table: Liên kết nhiều-nhiều Roles ↔ Permissions
create table public.role_permission
(
    permission_id bigint not null references public.permissions,
    role_id       bigint not null references public.roles,
    primary key (permission_id, role_id)
);
alter table public.role_permission owner to postgres;

-- 4. Users Table: Lưu thông tin người dùng
create table public.users
(
    enabled       boolean      not null,
    created_at    timestamp(6),
    id            bigint generated by default as identity primary key,
    token_version bigint       not null,
    updated_at    timestamp(6),
    avatar_url    varchar(255),
    pasword       varchar(255) not null,
    username      varchar(255) not null unique
);
alter table public.users owner to postgres;

-- 5. Rooms Table: Lưu thông tin phòng chat nhóm
create table public.rooms
(
    created_at timestamp(6),
    id         bigint generated by default as identity primary key,
    owner_id   bigint references public.users,
    updated_at timestamp(6),
    name       varchar(255) not null
);
alter table public.rooms owner to postgres;

-- 6. Invitations Table: Quản lý lời mời vào phòng
create table public.invitations
(
    created_at  timestamp(6),
    id          bigint generated by default as identity primary key,
    receiver_id bigint references public.users,
    room_id     bigint references public.rooms,
    sender_id   bigint references public.users,
    updated_at  timestamp(6),
    status      varchar(255) check (status in ('PENDING','ACCEPTED','DECLINED'))
);
alter table public.invitations owner to postgres;

-- 7. Join_Requests Table: Người dùng yêu cầu tham gia phòng
create table public.join_requests
(
    created_at timestamp(6),
    id         bigint generated by default as identity primary key,
    room_id    bigint references public.rooms,
    sender_id  bigint references public.users,
    updated_at timestamp(6),
    status     varchar(255) check (status in ('PENDING','ACCEPTED','DECLINED'))
);
alter table public.join_requests owner to postgres;

-- 8. Messages Table: Lưu trữ tin nhắn cá nhân và nhóm
create table public.messages
(
    created_at  timestamp(6),
    id          bigint generated by default as identity primary key,
    receiver_id bigint references public.users,
    room_id     bigint references public.rooms,
    sender_id   bigint references public.users,
    updated_at  timestamp(6),
    content     varchar(255) not null,
    type        varchar(255) check (type in ('DIRECT','ROOM'))
);
alter table public.messages owner to postgres;

-- 9. User_Role Table: Liên kết nhiều-nhiều Users ↔ Roles
create table public.user_role
(
    role_id bigint not null references public.roles,
    user_id bigint not null references public.users,
    primary key (role_id, user_id)
);
alter table public.user_role owner to postgres;

-- 10. User_Room Table: Liên kết người dùng với phòng chat, vai trò và biệt danh
create table public.user_room
(
    created_at timestamp(6),
    id         bigint generated by default as identity primary key,
    role_id    bigint references public.roles,
    room_id    bigint references public.rooms,
    updated_at timestamp(6),
    user_id    bigint references public.users,
    nick_name  varchar(255)
);
alter table public.user_room owner to postgres;
```

## 📝 GHI CHÚ

- **Port mặc định:** 8080
- **JWT Token:** Lưu trong header `Authorization: Bearer <token>`
- **Redis:** Dùng để cache danh sách user online, session
- **WebSocket:** Sử dụng STOMP protocol qua SockJS
- **Database Migration:** Sử dụng Flyway hoặc Liquibase (nếu cần)
- **Logging:** Log files được lưu tại `logs/application.log`
- **Environment Variables:** Có thể config trong file `.env` hoặc `docker-compose.yml`

### Security Notes

- Đổi `JWT_SECRET` trong production
- Sử dụng HTTPS trong production
- Enable CORS cho frontend domain cụ thể
- Rate limiting cho API endpoints
