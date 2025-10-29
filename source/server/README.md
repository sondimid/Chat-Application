# MODULE SERVER

> 📘 *Backend của ứng dụng Chat App xây dựng bằng Java Spring Boot, cung cấp REST API và WebSocket cho real-time messaging.*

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

| Thành phần | Công nghệ |
|------------|-----------|
| Ngôn ngữ | Java 17 |
| Framework | Spring Boot 3.2.x |
| Database | PostgreSQL 15 |
| Cache | Redis 7.x |
| WebSocket | Spring WebSocket + STOMP |
| Security | Spring Security + JWT |
| Container | Docker + Docker Compose |
| Build Tool | Maven 3.9.x |

---

## 🚀 HƯỚNG DẪN CHẠY

### Yêu cầu hệ thống
- Java 17+
- Maven 3.9+
- Docker & Docker Compose

### Cài đặt và khởi động với Docker

```bash
# Clone repository
git clone <repo-url>
cd server

# Khởi động các services (PostgreSQL, Redis, App)
docker-compose up -d

# Kiểm tra logs
docker-compose logs -f app
```

### Chạy local (không dùng Docker)

```bash
# Cài đặt dependencies
mvn clean install

# Khởi động PostgreSQL và Redis bằng Docker
docker-compose up -d postgres redis

# Chạy ứng dụng
mvn spring-boot:run
```

Server chạy tại: `http://localhost:8080`

WebSocket endpoint: `ws://localhost:8080/ws`

---

## 🔗 API ENDPOINTS

### Authentication

| Endpoint | Method | Input | Output |
|----------|--------|-------|--------|
| `/api/auth/register` | POST | `{"username":"string", "email":"string", "password":"string"}` | `{"token":"jwt_token", "user":{...}}` |
| `/api/auth/login` | POST | `{"email":"string", "password":"string"}` | `{"token":"jwt_token", "user":{...}}` |
| `/api/auth/refresh` | POST | `{"refreshToken":"string"}` | `{"token":"jwt_token"}` |

### Users

| Endpoint | Method | Input | Output |
|----------|--------|-------|--------|
| `/api/users/me` | GET | — | `{"id":"uuid", "username":"string", ...}` |
| `/api/users/{id}` | GET | — | `{"id":"uuid", "username":"string", ...}` |
| `/api/users/online` | GET | — | `[{"id":"uuid", "username":"string"}]` |

### Messages

| Endpoint | Method | Input | Output |
|----------|--------|-------|--------|
| `/api/messages/room/{roomId}` | GET | `?page=0&size=50` | `{"content":[...], "totalPages":10}` |
| `/api/messages/send` | POST | `{"roomId":"uuid", "content":"string"}` | `{"id":"uuid", "content":"string", ...}` |
| `/api/messages/{id}` | DELETE | — | `{"success":true}` |

### Rooms

| Endpoint | Method | Input | Output |
|----------|--------|-------|--------|
| `/api/rooms` | GET | — | `[{"id":"uuid", "name":"string", ...}]` |
| `/api/rooms/create` | POST | `{"name":"string", "type":"GROUP"}` | `{"id":"uuid", "name":"string", ...}` |
| `/api/rooms/{id}/members` | GET | — | `[{"id":"uuid", "username":"string"}]` |

### WebSocket

| Destination | Description |
|-------------|-------------|
| `/app/chat.send` | Gửi tin nhắn real-time |
| `/topic/room.{roomId}` | Subscribe để nhận tin nhắn của phòng |
| `/topic/user.{userId}` | Subscribe để nhận thông báo cá nhân |
| `/app/chat.typing` | Thông báo đang nhập |

---

## 📦 CẤU TRÚC PROJECT

```
server/
├── src/
│   ├── main/
│   │   ├── java/com/chatapp/
│   │   │   ├── ChatAppApplication.java
│   │   │   ├── config/
│   │   │   │   ├── SecurityConfig.java
│   │   │   │   ├── WebSocketConfig.java
│   │   │   │   └── RedisConfig.java
│   │   │   ├── controller/
│   │   │   │   ├── AuthController.java
│   │   │   │   ├── MessageController.java
│   │   │   │   ├── RoomController.java
│   │   │   │   └── UserController.java
│   │   │   ├── model/
│   │   │   │   ├── User.java
│   │   │   │   ├── Message.java
│   │   │   │   └── Room.java
│   │   │   ├── repository/
│   │   │   │   ├── UserRepository.java
│   │   │   │   ├── MessageRepository.java
│   │   │   │   └── RoomRepository.java
│   │   │   ├── service/
│   │   │   │   ├── AuthService.java
│   │   │   │   ├── MessageService.java
│   │   │   │   ├── RoomService.java
│   │   │   │   └── RedisService.java
│   │   │   ├── security/
│   │   │   │   ├── JwtTokenProvider.java
│   │   │   │   └── JwtAuthenticationFilter.java
│   │   │   └── dto/
│   │   │       ├── LoginRequest.java
│   │   │       ├── MessageRequest.java
│   │   │       └── ApiResponse.java
│   │   └── resources/
│   │       ├── application.yml
│   │       └── application-prod.yml
│   └── test/
│       └── java/com/chatapp/
│           └── ...
├── Dockerfile
├── docker-compose.yml
├── pom.xml
└── README.md
```

---

## 🐳 DOCKER CONFIGURATION

### docker-compose.yml

```yaml
version: '3.8'

services:
  postgres:
    image: postgres:15-alpine
    environment:
      POSTGRES_DB: chatapp
      POSTGRES_USER: chatuser
      POSTGRES_PASSWORD: chatpass
    ports:
      - "5432:5432"
    volumes:
      - postgres_data:/var/lib/postgresql/data

  redis:
    image: redis:7-alpine
    ports:
      - "6379:6379"
    volumes:
      - redis_data:/data

  app:
    build: .
    ports:
      - "8080:8080"
    environment:
      SPRING_PROFILES_ACTIVE: prod
      DB_HOST: postgres
      DB_PORT: 5432
      DB_NAME: chatapp
      DB_USER: chatuser
      DB_PASSWORD: chatpass
      REDIS_HOST: redis
      REDIS_PORT: 6379
      JWT_SECRET: your-secret-key-change-in-production
    depends_on:
      - postgres
      - redis

volumes:
  postgres_data:
  redis_data:
```

---

## 🔧 CONFIGURATION

### application.yml

```yaml
spring:
  datasource:
    url: jdbc:postgresql://${DB_HOST:localhost}:${DB_PORT:5432}/${DB_NAME:chatapp}
    username: ${DB_USER:chatuser}
    password: ${DB_PASSWORD:chatpass}
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: false
  redis:
    host: ${REDIS_HOST:localhost}
    port: ${REDIS_PORT:6379}

server:
  port: 8080

jwt:
  secret: ${JWT_SECRET:defaultSecretKeyChangeThis}
  expiration: 86400000 # 24 hours
```

---

## 🧪 TEST

### Test health endpoint
```bash
curl http://localhost:8080/actuator/health
```

### Test registration
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"testuser","email":"test@example.com","password":"password123"}'
```

### Test WebSocket connection
```javascript
const socket = new SockJS('http://localhost:8080/ws');
const stompClient = Stomp.over(socket);

stompClient.connect({}, function(frame) {
    console.log('Connected: ' + frame);
    stompClient.subscribe('/topic/room.123', function(message) {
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

### Users Table
```sql
CREATE TABLE users (
    id UUID PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    avatar_url VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

### Messages Table
```sql
CREATE TABLE messages (
    id UUID PRIMARY KEY,
    content TEXT NOT NULL,
    sender_id UUID REFERENCES users(id),
    room_id UUID REFERENCES rooms(id),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    is_deleted BOOLEAN DEFAULT FALSE
);
```

### Rooms Table
```sql
CREATE TABLE rooms (
    id UUID PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    type VARCHAR(20) NOT NULL, -- DIRECT, GROUP
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

---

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