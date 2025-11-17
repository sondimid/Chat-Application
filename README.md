# BÀI TẬP LỚN: LẬP TRÌNH MẠNG  

## Chat Application Real-time

---

## 🧑‍💻 THÔNG TIN NHÓM

| STT | Họ và Tên | MSSV | Email | Đóng góp |
|-----|-----------|------|-------|----------|
| 1 | Đào Ngọc Sơn | B22DCCN689 | daongocson12022004@gmail.com | Client + Server|
| 2 | Nguyễn Văn Tiến | B22DCCN725 | tien041004@gmail.com | Server |
| 3 | Ngô Hồng Phúc | B22CCCN629 | phuctruykichcf@gmail.com| Server |

**Tên nhóm:** Nhóm 19 – Lập trình mạng  
**Chủ đề đã đăng ký:** Chat Application Real-time

---

## 🧠 MÔ TẢ HỆ THỐNG

Hệ thống ChatApp bao gồm hai thành phần chính: **Client** và **Server**.

### 1️⃣ Server
- Xử lý các yêu cầu từ client thông qua **HTTP / REST API** và **WebSocket (STOMP)**.  
- Cung cấp các chức năng chính:
  - **Đăng ký / Đăng nhập** người dùng.  
  - **Quản lý người dùng**: tìm kiếm, hiển thị danh sách người dùng.  
  - **Quản lý phòng chat nhóm**: tạo nhóm, chat , lưu trữ tin nhắn.  
  - **Quản lý tin nhắn**: gửi/nhận tin nhắn cá nhân và nhóm theo thời gian thực.  

### 2️⃣ Client
- Là ứng dụng **React** cung cấp giao diện tương tác cho người dùng.  
- Chức năng chính:
  - **Giao diện chat cá nhân và nhóm**: hiển thị tin nhắn, tên, avatar, thời gian gửi.  
  - **Kết nối WebSocket**: nhận tin nhắn real-time và gửi tin nhắn đến server.  
  - **Gửi yêu cầu HTTP**: đăng ký, đăng nhập, tìm kiếm người dùng, tạo nhóm.  

### 🔹 Luồng hoạt động
1. Client gửi **request HTTP** đến server để thực hiện các thao tác: đăng nhập, tìm kiếm user, tạo nhóm.  
2. Client kết nối **WebSocket** để subscribe các kênh tin nhắn:
   - **Cá nhân**: `/user/queue/messages`  
   - **Nhóm**: `/topic/{roomId}`  
3. Server xử lý tin nhắn và broadcast lại cho các client tương ứng theo subscription.  


**Cấu trúc logic tổng quát:**
```
client  <-->  server  <-->  (database / redis)
```

**Sơ đồ hệ thống:**

![alt text](statics/diagram.png)

---

## ⚙️ CÔNG NGHỆ SỬ DỤNG

> Liệt kê công nghệ, framework, thư viện chính mà nhóm sử dụng.

| Thành phần | Công nghệ | Ghi chú |
|------------|-----------|---------|
| Server | Java JDK 17 + Spring Boot | REST API |
| Client | Reactjs + Axios | Giao tiếp HTTP |
| Database | Postgresql | Lưu trữ dữ thông tin user và message |
| Triển khai | Docker | Cài đặt image Redis |

---

## 🚀 HƯỚNG DẪN CHẠY DỰ ÁN

### 1. Clone repository
```bash
git clone https://github.com/jnp2018/mid-project-689725629
cd mid-project-689725629/
```

### 2. Chạy server
```bash
cd source/server
docker-compose up -d postgres redis
mvn clean package
mvn spring-boot:run
```

### 3. Chạy client
```bash
cd source/client
npm install
npm start
```

## 🔗 GIAO TIẾP (GIAO THỨC SỬ DỤNG)

| Endpoint                         | Protocol | Method    | Input                                               | Output                                                             |
| -------------------------------- | -------- | --------- | --------------------------------------------------- | ------------------------------------------------------------------ |
| `/api/v1/auth/register`          | HTTP/1.1 | POST      | `{"username":"john","password":"1234"}`             | `{"id":1,"username":"john"}`                                       |
| `/api/v1/auth/login`             | HTTP/1.1 | POST      | `{"username":"john","password":"1234"}`             | `{"ACCEES":"<jwt-token>", "REFRESH:"<refresh-token>"}`                                          
| `/app/user` (WebSocket)          | STOMP    | SEND      | `{"senderId":1,"receiverId":2,"content":"Hello"}`   | Tin nhắn được gửi tới user 2                                       |
| `/app/room` (WebSocket)          | STOMP    | SEND      | `{"senderId":1,"roomId":5,"content":"Hi everyone"}` | Tin nhắn được gửi tới tất cả thành viên trong room 5               |
| `/user/queue/messages` (WS)      | STOMP    | SUBSCRIBE | —                                                   | Nhận tin nhắn cá nhân                                              |
| `/topic/{roomId}` (WS)           | STOMP    | SUBSCRIBE | —                                                   | Nhận tin nhắn nhóm                                                 |


---

## 📊 KẾT QUẢ THỰC NGHIỆM

> Đưa ảnh chụp kết quả hoặc mô tả log chạy thử.
> 
# Chat Person to Person
![img.png](statics/img.png)![Demo Result](./statics/result.png)

# Chat Group
![img_1.png](statics/img_1.png)

#Log Server
![img_2.png](statics/img_2.png)
---

## 🧩 CẤU TRÚC DỰ ÁN
```
mid-project-689725629
├─ .idea
│  ├─ mid-project-689725629.iml
│  ├─ misc.xml
│  ├─ modules.xml
│  ├─ vcs.xml
│  └─ workspace.xml
├─ image.png
├─ INSTRUCTION.md
├─ README.md
├─ source
│  ├─ .idea
│  │  ├─ misc.xml
│  │  ├─ modules.xml
│  │  ├─ source.iml
│  │  ├─ vcs.xml
│  │  └─ workspace.xml
│  ├─ client
│  │  ├─ .idea
│  │  │  ├─ client.iml
│  │  │  ├─ inspectionProfiles
│  │  │  │  └─ Project_Default.xml
│  │  │  ├─ misc.xml
│  │  │  ├─ modules.xml
│  │  │  ├─ vcs.xml
│  │  │  └─ workspace.xml
│  │  ├─ build
│  │  │  ├─ favicon.ico
│  │  │  ├─ manifest.json
│  │  │  └─ robots.txt
│  │  ├─ package-lock.json
│  │  ├─ package.json
│  │  ├─ public
│  │  │  ├─ favicon.ico
│  │  │  ├─ index.html
│  │  │  ├─ manifest.json
│  │  │  └─ robots.txt
│  │  ├─ README.md
│  │  ├─ src
│  │  │  ├─ App.css
│  │  │  ├─ App.js
│  │  │  ├─ App.test.js
│  │  │  ├─ assets
│  │  │  │  ├─ avatar.svg
│  │  │  │  ├─ chat-bg.png
│  │  │  │  ├─ HD-wallpaper-whatsapp-l-background-doodle-pattern-patterns.jpg
│  │  │  │  ├─ img1.jpg
│  │  │  │  ├─ img2.jpg
│  │  │  │  ├─ img3.jpg
│  │  │  │  ├─ img5.jpg
│  │  │  │  ├─ img6.jpg
│  │  │  │  └─ tutorialsdev.png
│  │  │  ├─ components
│  │  │  │  ├─ Button
│  │  │  │  │  └─ index.js
│  │  │  │  ├─ ChatArea
│  │  │  │  │  └─ index.js
│  │  │  │  ├─ ChatHeader
│  │  │  │  │  └─ index.js
│  │  │  │  ├─ CreateGroupModal
│  │  │  │  │  └─ index.js
│  │  │  │  ├─ HeaderUser
│  │  │  │  │  └─ index.js
│  │  │  │  ├─ Input
│  │  │  │  │  └─ index.js
│  │  │  │  ├─ MessageBubble
│  │  │  │  │  └─ index.js
│  │  │  │  ├─ MessageInput
│  │  │  │  │  └─ index.js
│  │  │  │  ├─ RightSidebar
│  │  │  │  │  └─ index.js
│  │  │  │  └─ Sidebar
│  │  │  │     └─ index.js
│  │  │  ├─ index.css
│  │  │  ├─ index.js
│  │  │  ├─ logo.svg
│  │  │  ├─ modules
│  │  │  │  ├─ Dashboard
│  │  │  │  │  └─ index.js
│  │  │  │  ├─ Form
│  │  │  │  │  └─ index.js
│  │  │  │  ├─ GroupChat
│  │  │  │  │  └─ index.js
│  │  │  │  └─ PersonalChat
│  │  │  │     └─ index.js
│  │  │  ├─ reportWebVitals.js
│  │  │  └─ setupTests.js
│  │  └─ tailwind.config.js
│  ├─ README.md
│  └─ server
│     ├─ .idea
│     │  ├─ compiler.xml
│     │  ├─ encodings.xml
│     │  ├─ jarRepositories.xml
│     │  ├─ misc.xml
│     │  ├─ uiDesigner.xml
│     │  ├─ vcs.xml
│     │  └─ workspace.xml
│     ├─ .mvn
│     │  └─ wrapper
│     │     └─ maven-wrapper.properties
│     ├─ pom.xml
│     ├─ README.md
│     ├─ src
│     │  ├─ main
│     │  │  ├─ java
│     │  │  │  └─ com
│     │  │  │     └─ example
│     │  │  │        └─ server
│     │  │  │           ├─ .idea
│     │  │  │           │  ├─ misc.xml
│     │  │  │           │  ├─ modules.xml
│     │  │  │           │  ├─ vcs.xml
│     │  │  │           │  └─ workspace.xml
│     │  │  │           ├─ Config
│     │  │  │           │  ├─ AppInitConfig.java
│     │  │  │           │  ├─ CustomAuthenticationEntryPoint.java
│     │  │  │           │  ├─ CustomJwtAuthorityConverter.java
│     │  │  │           │  ├─ CustomTokenResolver.java
│     │  │  │           │  ├─ RoomSecurity.java
│     │  │  │           │  ├─ SecurityConfig.java
│     │  │  │           │  ├─ WebConfig.java
│     │  │  │           │  └─ WebSocketConfig
│     │  │  │           │     ├─ AuthHandShake.java
│     │  │  │           │     ├─ ChannelInterceptorCustom.java
│     │  │  │           │     ├─ HandleCommand
│     │  │  │           │     │  ├─ ConnectHandler.java
│     │  │  │           │     │  ├─ DisconnectHandler.java
│     │  │  │           │     │  ├─ Handler.java
│     │  │  │           │     │  ├─ PublishHandler.java
│     │  │  │           │     │  ├─ SendHandler.java
│     │  │  │           │     │  └─ SubscribeHandler.java
│     │  │  │           │     └─ WebSocketConfig.java
│     │  │  │           ├─ controller
│     │  │  │           │  ├─ AdminController.java
│     │  │  │           │  ├─ InvitationController.java
│     │  │  │           │  ├─ JoinRequestController.java
│     │  │  │           │  ├─ MessageController.java
│     │  │  │           │  ├─ RoleController.java
│     │  │  │           │  ├─ RoomController.java
│     │  │  │           │  └─ UserController.java
│     │  │  │           ├─ DTOs
│     │  │  │           │  ├─ request
│     │  │  │           │  │  ├─ ChangePasswordUserReq.java
│     │  │  │           │  │  ├─ CreateImageReq.java
│     │  │  │           │  │  ├─ CreateInvitationReq.java
│     │  │  │           │  │  ├─ CreateJoinRequestReq.java
│     │  │  │           │  │  ├─ CreateMessageReq.java
│     │  │  │           │  │  ├─ CreateMessageRoomReq.java
│     │  │  │           │  │  ├─ CreatePermissionReq.java
│     │  │  │           │  │  ├─ CreateRoleReq.java
│     │  │  │           │  │  ├─ CreateRoomReq.java
│     │  │  │           │  │  ├─ CreateUserReq.java
│     │  │  │           │  │  ├─ LoginUserReq.java
│     │  │  │           │  │  ├─ ResponseInvitationReq.java
│     │  │  │           │  │  ├─ ResponseJoinRequestReq.java
│     │  │  │           │  │  ├─ UpdatePermissionReq.java
│     │  │  │           │  │  └─ UpdateRoleReq.java
│     │  │  │           │  └─ response
│     │  │  │           │     ├─ InvitationResponse.java
│     │  │  │           │     ├─ JoinRequestResponse.java
│     │  │  │           │     ├─ LastMessageResponse.java
│     │  │  │           │     ├─ MessageResponse.java
│     │  │  │           │     ├─ PermissionResponse.java
│     │  │  │           │     ├─ Response.java
│     │  │  │           │     ├─ ResponseUtil.java
│     │  │  │           │     ├─ RoleResponse.java
│     │  │  │           │     ├─ RoomResponse.java
│     │  │  │           │     ├─ SummaryRoomResponse.java
│     │  │  │           │     ├─ SummaryUserResponse.java
│     │  │  │           │     ├─ TokenResponse.java
│     │  │  │           │     └─ UserResponse.java
│     │  │  │           ├─ entity
│     │  │  │           │  ├─ BaseEntity.java
│     │  │  │           │  ├─ InvitationEntity.java
│     │  │  │           │  ├─ JoinRequestEntity.java
│     │  │  │           │  ├─ MessageEntity.java
│     │  │  │           │  ├─ PermissionEntity.java
│     │  │  │           │  ├─ RoleEntity.java
│     │  │  │           │  ├─ RoomEntity.java
│     │  │  │           │  ├─ UserEntity.java
│     │  │  │           │  └─ UserRoom.java
│     │  │  │           ├─ enums
│     │  │  │           │  ├─ Message.java
│     │  │  │           │  ├─ MessageType.java
│     │  │  │           │  ├─ Permission.java
│     │  │  │           │  ├─ RequestStatus.java
│     │  │  │           │  ├─ Role.java
│     │  │  │           │  ├─ Status.java
│     │  │  │           │  └─ TokenType.java
│     │  │  │           ├─ exception
│     │  │  │           │  ├─ AppException.java
│     │  │  │           │  ├─ ErrorCode.java
│     │  │  │           │  ├─ GlobalExceptionHandler.java
│     │  │  │           │  └─ ResourceNotFoundException.java
│     │  │  │           ├─ mapper
│     │  │  │           │  ├─ InvitationMapper.java
│     │  │  │           │  ├─ JoinRequestMapper.java
│     │  │  │           │  ├─ MessageMapper.java
│     │  │  │           │  ├─ PermissionMapper.java
│     │  │  │           │  ├─ RoleMapper.java
│     │  │  │           │  ├─ RoomMapper.java
│     │  │  │           │  └─ UserMapper.java
│     │  │  │           ├─ repository
│     │  │  │           │  ├─ InvitationRepository.java
│     │  │  │           │  ├─ JoinRequestRepository.java
│     │  │  │           │  ├─ MessageRepository.java
│     │  │  │           │  ├─ PermissionRepository.java
│     │  │  │           │  ├─ RoleRepository.java
│     │  │  │           │  ├─ RoomRepository.java
│     │  │  │           │  ├─ UserRepository.java
│     │  │  │           │  └─ UserRoomRepository.java
│     │  │  │           ├─ ServerApplication.java
│     │  │  │           ├─ service
│     │  │  │           │  ├─ AdminUserService.java
│     │  │  │           │  ├─ CloudinaryService.java
│     │  │  │           │  ├─ factory
│     │  │  │           │  │  ├─ InvitationFactory.java
│     │  │  │           │  │  ├─ JoinRequestFactory.java
│     │  │  │           │  │  ├─ JwtFactory.java
│     │  │  │           │  │  ├─ MessageFactory.java
│     │  │  │           │  │  ├─ RoomFactory.java
│     │  │  │           │  │  └─ UserRoomFactory.java
│     │  │  │           │  ├─ handler
│     │  │  │           │  │  ├─ AcceptInvitationHandler.java
│     │  │  │           │  │  ├─ AcceptJoinRequestHandler.java
│     │  │  │           │  │  ├─ DeclineInvitationHandler.java
│     │  │  │           │  │  ├─ DeclineJoinRequestHandler.java
│     │  │  │           │  │  ├─ ResponseInvitationHandler.java
│     │  │  │           │  │  └─ ResponseJoinRequestHandler.java
│     │  │  │           │  ├─ Impl
│     │  │  │           │  │  ├─ AdminUserServiceImpl.java
│     │  │  │           │  │  ├─ CloudinaryServiceImpl.java
│     │  │  │           │  │  ├─ InvitationServiceImpl.java
│     │  │  │           │  │  ├─ JoinRequestServiceImpl.java
│     │  │  │           │  │  ├─ JwtServiceImpl.java
│     │  │  │           │  │  ├─ MessageServiceImpl.java
│     │  │  │           │  │  ├─ RoleServiceImpl.java
│     │  │  │           │  │  ├─ RoomServiceImpl.java
│     │  │  │           │  │  ├─ UserRoomServiceImpl.java
│     │  │  │           │  │  └─ UserServiceImpl.java
│     │  │  │           │  ├─ InvitationService.java
│     │  │  │           │  ├─ JoinRequestService.java
│     │  │  │           │  ├─ JwtService.java
│     │  │  │           │  ├─ MessageService.java
│     │  │  │           │  ├─ PermissionService.java
│     │  │  │           │  ├─ provider
│     │  │  │           │  │  ├─ InvitationProvider.java
│     │  │  │           │  │  ├─ JoinRequestProvider.java
│     │  │  │           │  │  ├─ MessageProvider.java
│     │  │  │           │  │  ├─ RoleProvider.java
│     │  │  │           │  │  ├─ RoomProvider.java
│     │  │  │           │  │  ├─ UserProvider.java
│     │  │  │           │  │  └─ UserRoomProvider.java
│     │  │  │           │  ├─ RoleService.java
│     │  │  │           │  ├─ RoomService.java
│     │  │  │           │  ├─ UserRoomService.java
│     │  │  │           │  ├─ UserService.java
│     │  │  │           │  └─ validator
│     │  │  │           │     ├─ InvitationValidator.java
│     │  │  │           │     ├─ JoinRequestValidator.java
│     │  │  │           │     ├─ RoomValidator.java
│     │  │  │           │     ├─ UserRoomValidator.java
│     │  │  │           │     └─ UserValidator.java
│     │  │  │           └─ utils
│     │  │  │              ├─ CookieUtils
│     │  │  │              │  └─ CookieUtils.java
│     │  │  │              └─ UserUtils
│     │  │  │                 └─ UserUtils.java
│     │  │  └─ resources
│     │  │     ├─ application.yml
│     │  │     ├─ static
│     │  │     └─ templates
│     │  └─ test
│     │     └─ java
│     │        └─ com
│     │           └─ example
│     │              └─ server
│     │                 └─ ServerApplicationTests.java
│     └─ target
│        ├─ base-backend-0.0.1-SNAPSHOT.jar
│        ├─ classes
│        │  ├─ application.yml
│        │  └─ com
│        │     └─ example
│        │        └─ server
│        │           ├─ Config
│        │           │  ├─ AppInitConfig.class
│        │           │  ├─ CustomAuthenticationEntryPoint.class
│        │           │  ├─ CustomJwtAuthorityConverter.class
│        │           │  ├─ CustomTokenResolver.class
│        │           │  ├─ RoomSecurity.class
│        │           │  ├─ SecurityConfig.class
│        │           │  ├─ WebConfig.class
│        │           │  └─ WebSocketConfig
│        │           │     ├─ AuthHandShake.class
│        │           │     ├─ ChannelInterceptorCustom.class
│        │           │     ├─ HandleCommand
│        │           │     │  ├─ ConnectHandler.class
│        │           │     │  ├─ DisconnectHandler.class
│        │           │     │  ├─ Handler.class
│        │           │     │  ├─ PublishHandler.class
│        │           │     │  ├─ SendHandler.class
│        │           │     │  └─ SubscribeHandler.class
│        │           │     ├─ WebSocketConfig$1.class
│        │           │     └─ WebSocketConfig.class
│        │           ├─ controller
│        │           │  ├─ AdminController.class
│        │           │  ├─ InvitationController.class
│        │           │  ├─ JoinRequestController.class
│        │           │  ├─ MessageController.class
│        │           │  ├─ RoleController.class
│        │           │  ├─ RoomController.class
│        │           │  └─ UserController.class
│        │           ├─ DTOs
│        │           │  ├─ request
│        │           │  │  ├─ ChangePasswordUserReq.class
│        │           │  │  ├─ CreateImageReq$CreateImageReqBuilder.class
│        │           │  │  ├─ CreateImageReq.class
│        │           │  │  ├─ CreateInvitationReq$CreateInvitationReqBuilder.class
│        │           │  │  ├─ CreateInvitationReq.class
│        │           │  │  ├─ CreateJoinRequestReq$CreateJoinRequestReqBuilder.class
│        │           │  │  ├─ CreateJoinRequestReq.class
│        │           │  │  ├─ CreateMessageReq$CreateMessageReqBuilder.class
│        │           │  │  ├─ CreateMessageReq.class
│        │           │  │  ├─ CreateMessageRoomReq.class
│        │           │  │  ├─ CreatePermissionReq.class
│        │           │  │  ├─ CreateRoleReq.class
│        │           │  │  ├─ CreateRoomReq$CreateRoomReqBuilder.class
│        │           │  │  ├─ CreateRoomReq.class
│        │           │  │  ├─ CreateUserReq.class
│        │           │  │  ├─ LoginUserReq.class
│        │           │  │  ├─ ResponseInvitationReq$ResponseInvitationReqBuilder.class
│        │           │  │  ├─ ResponseInvitationReq.class
│        │           │  │  ├─ ResponseJoinRequestReq$ResponseJoinRequestReqBuilder.class
│        │           │  │  ├─ ResponseJoinRequestReq.class
│        │           │  │  ├─ UpdatePermissionReq.class
│        │           │  │  └─ UpdateRoleReq.class
│        │           │  └─ response
│        │           │     ├─ InvitationResponse.class
│        │           │     ├─ JoinRequestResponse.class
│        │           │     ├─ LastMessageResponse$LastMessageResponseBuilder.class
│        │           │     ├─ LastMessageResponse.class
│        │           │     ├─ MessageResponse$MessageResponseBuilder.class
│        │           │     ├─ MessageResponse.class
│        │           │     ├─ PermissionResponse$PermissionResponseBuilder.class
│        │           │     ├─ PermissionResponse.class
│        │           │     ├─ Response$ResponseBuilder.class
│        │           │     ├─ Response.class
│        │           │     ├─ ResponseUtil.class
│        │           │     ├─ RoleResponse$RoleResponseBuilder.class
│        │           │     ├─ RoleResponse.class
│        │           │     ├─ RoomResponse$RoomResponseBuilder.class
│        │           │     ├─ RoomResponse.class
│        │           │     ├─ SummaryRoomResponse.class
│        │           │     ├─ SummaryUserResponse$SummaryUserResponseBuilder.class
│        │           │     ├─ SummaryUserResponse.class
│        │           │     ├─ TokenResponse$TokenResponseBuilder.class
│        │           │     ├─ TokenResponse.class
│        │           │     ├─ UserResponse$UserResponseBuilder.class
│        │           │     └─ UserResponse.class
│        │           ├─ entity
│        │           │  ├─ BaseEntity.class
│        │           │  ├─ InvitationEntity$InvitationEntityBuilder.class
│        │           │  ├─ InvitationEntity.class
│        │           │  ├─ JoinRequestEntity$JoinRequestEntityBuilder.class
│        │           │  ├─ JoinRequestEntity.class
│        │           │  ├─ MessageEntity$MessageEntityBuilder.class
│        │           │  ├─ MessageEntity.class
│        │           │  ├─ PermissionEntity$PermissionEntityBuilder.class
│        │           │  ├─ PermissionEntity.class
│        │           │  ├─ RoleEntity$RoleEntityBuilder.class
│        │           │  ├─ RoleEntity.class
│        │           │  ├─ RoomEntity$RoomEntityBuilder.class
│        │           │  ├─ RoomEntity.class
│        │           │  ├─ UserEntity$UserEntityBuilder.class
│        │           │  ├─ UserEntity.class
│        │           │  ├─ UserRoom$UserRoomBuilder.class
│        │           │  └─ UserRoom.class
│        │           ├─ enums
│        │           │  ├─ Message.class
│        │           │  ├─ MessageType.class
│        │           │  ├─ Permission.class
│        │           │  ├─ RequestStatus.class
│        │           │  ├─ Role.class
│        │           │  ├─ Status.class
│        │           │  └─ TokenType.class
│        │           ├─ exception
│        │           │  ├─ AppException.class
│        │           │  ├─ ErrorCode.class
│        │           │  ├─ GlobalExceptionHandler.class
│        │           │  └─ ResourceNotFoundException.class
│        │           ├─ mapper
│        │           │  ├─ InvitationMapper.class
│        │           │  ├─ InvitationMapperImpl.class
│        │           │  ├─ JoinRequestMapper.class
│        │           │  ├─ JoinRequestMapperImpl.class
│        │           │  ├─ MessageMapper.class
│        │           │  ├─ MessageMapperImpl.class
│        │           │  ├─ PermissionMapper.class
│        │           │  ├─ PermissionMapperImpl.class
│        │           │  ├─ RoleMapper.class
│        │           │  ├─ RoleMapperImpl.class
│        │           │  ├─ RoomMapper.class
│        │           │  ├─ RoomMapperImpl.class
│        │           │  ├─ UserMapper.class
│        │           │  └─ UserMapperImpl.class
│        │           ├─ repository
│        │           │  ├─ InvitationRepository.class
│        │           │  ├─ JoinRequestRepository.class
│        │           │  ├─ MessageRepository.class
│        │           │  ├─ PermissionRepository.class
│        │           │  ├─ RoleRepository.class
│        │           │  ├─ RoomRepository.class
│        │           │  ├─ UserRepository.class
│        │           │  └─ UserRoomRepository.class
│        │           ├─ ServerApplication.class
│        │           ├─ service
│        │           │  ├─ AdminUserService.class
│        │           │  ├─ CloudinaryService.class
│        │           │  ├─ factory
│        │           │  │  ├─ InvitationFactory.class
│        │           │  │  ├─ JoinRequestFactory.class
│        │           │  │  ├─ JwtFactory.class
│        │           │  │  ├─ MessageFactory.class
│        │           │  │  ├─ RoomFactory.class
│        │           │  │  └─ UserRoomFactory.class
│        │           │  ├─ handler
│        │           │  │  ├─ AcceptInvitationHandler.class
│        │           │  │  ├─ AcceptJoinRequestHandler.class
│        │           │  │  ├─ DeclineInvitationHandler.class
│        │           │  │  ├─ DeclineJoinRequestHandler.class
│        │           │  │  ├─ ResponseInvitationHandler.class
│        │           │  │  └─ ResponseJoinRequestHandler.class
│        │           │  ├─ Impl
│        │           │  │  ├─ AdminUserServiceImpl.class
│        │           │  │  ├─ CloudinaryServiceImpl.class
│        │           │  │  ├─ InvitationServiceImpl.class
│        │           │  │  ├─ JoinRequestServiceImpl.class
│        │           │  │  ├─ JwtServiceImpl.class
│        │           │  │  ├─ MessageServiceImpl.class
│        │           │  │  ├─ RoleServiceImpl.class
│        │           │  │  ├─ RoomServiceImpl.class
│        │           │  │  ├─ UserRoomServiceImpl.class
│        │           │  │  └─ UserServiceImpl.class
│        │           │  ├─ InvitationService.class
│        │           │  ├─ JoinRequestService.class
│        │           │  ├─ JwtService.class
│        │           │  ├─ MessageService.class
│        │           │  ├─ PermissionService.class
│        │           │  ├─ provider
│        │           │  │  ├─ InvitationProvider.class
│        │           │  │  ├─ JoinRequestProvider.class
│        │           │  │  ├─ MessageProvider.class
│        │           │  │  ├─ RoleProvider.class
│        │           │  │  ├─ RoomProvider.class
│        │           │  │  ├─ UserProvider.class
│        │           │  │  └─ UserRoomProvider.class
│        │           │  ├─ RoleService.class
│        │           │  ├─ RoomService.class
│        │           │  ├─ UserRoomService.class
│        │           │  ├─ UserService.class
│        │           │  └─ validator
│        │           │     ├─ InvitationValidator.class
│        │           │     ├─ JoinRequestValidator.class
│        │           │     ├─ RoomValidator.class
│        │           │     ├─ UserRoomValidator.class
│        │           │     └─ UserValidator.class
│        │           └─ utils
│        │              ├─ CookieUtils
│        │              │  └─ CookieUtils.class
│        │              └─ UserUtils
│        │                 └─ UserUtils.class
│        ├─ generated-sources
│        │  └─ annotations
│        │     └─ com
│        │        └─ example
│        │           └─ server
│        │              └─ mapper
│        │                 ├─ InvitationMapperImpl.java
│        │                 ├─ JoinRequestMapperImpl.java
│        │                 ├─ MessageMapperImpl.java
│        │                 ├─ PermissionMapperImpl.java
│        │                 ├─ RoleMapperImpl.java
│        │                 ├─ RoomMapperImpl.java
│        │                 └─ UserMapperImpl.java
│        ├─ generated-test-sources
│        │  └─ test-annotations
│        ├─ maven-archiver
│        │  └─ pom.properties
│        ├─ maven-status
│        │  └─ maven-compiler-plugin
│        │     ├─ compile
│        │     │  └─ default-compile
│        │     │     ├─ createdFiles.lst
│        │     │     └─ inputFiles.lst
│        │     └─ testCompile
│        │        └─ default-testCompile
│        │           ├─ createdFiles.lst
│        │           └─ inputFiles.lst
│        ├─ surefire-reports
│        │  ├─ 2025-11-17T01-05-14_489.dumpstream
│        │  ├─ com.example.server.ServerApplicationTests.txt
│        │  └─ TEST-com.example.server.ServerApplicationTests.xml
│        └─ test-classes
│           └─ com
│              └─ example
│                 └─ server
│                    └─ ServerApplicationTests.class
└─ statics
   ├─ diagram.png
   └─ logo.png

```

---

## 🧩 HƯỚNG PHÁT TRIỂN THÊM

> Nêu ý tưởng mở rộng hoặc cải tiến hệ thống.

- [X] Triển khai trên cloud

---

## 📝 GHI CHÚ

- Repo tuân thủ đúng cấu trúc đã hướng dẫn trong `INSTRUCTION.md`.
- Đảm bảo test kỹ trước khi submit.

---

## 📚 TÀI LIỆU THAM KHẢO

1. **Spring Framework Documentation**  
   [https://docs.spring.io/spring-framework/reference/index.html](https://docs.spring.io/spring-framework/reference/index.html)

2. **Spring WebSocket Guide**  
   [https://docs.spring.io/spring-framework/reference/web/websocket.html](https://docs.spring.io/spring-framework/reference/web/websocket.html)

3. **STOMP.js Usage Guide**  
   [https://stomp-js.github.io/stomp-websocket/codo/extra/docs-src/Usage.md.html](https://stomp-js.github.io/stomp-websocket/codo/extra/docs-src/Usage.md.html)

4. **Video Tutorial: Real-Time Chat with WebSocket & STOMP**  
   [https://www.youtube.com/watch?v=2XqNhraUdek&list=PLdLUE-L26MMbXYkddCi6Cb1jy5dKczosk](https://www.youtube.com/watch?v=2XqNhraUdek&list=PLdLUE-L26MMbXYkddCi6Cb1jy5dKczosk)