# MODULE CLIENT

---

## 🎯 MỤC TIÊU

Client chịu trách nhiệm:

- Kết nối và duy trì WebSocket với server để nhận/gửi tin nhắn theo thời gian thực.

- Gửi yêu cầu đến server cho các chức năng như đăng nhập, đăng ký, tìm kiếm người dùng, tạo nhóm.

- Hiển thị giao diện cho người dùng: chat cá nhân, chat nhóm, danh sách người dùng.

- Cung cấp trải nghiệm tương tác trực tiếp, cho phép nhắn tin mà không cần reload trang.

---

## ⚙️ CÔNG NGHỆ SỬ DỤNG

| Thành phần | Công nghệ |
|------------|-----------|
| Ngôn ngữ | Reactjs |
| Thư viện chính | Axios / STOMP.js / SockJS |
| Giao thức | HTTP / WebSocket |

---

## 🚀 HƯỚNG DẪN CHẠY

### Cài đặt
```bash
npm install
```

### Chạy chương trình
```bash
npm start
```

### Cấu hình
- Server URL: `http://localhost:8080`
---

## 📦 CẤU TRÚC
```
client
├─ .idea
│  ├─ client.iml
│  ├─ inspectionProfiles
│  │  └─ Project_Default.xml
│  ├─ misc.xml
│  ├─ modules.xml
│  ├─ vcs.xml
│  └─ workspace.xml
├─ build
│  ├─ favicon.ico
│  ├─ manifest.json
│  └─ robots.txt
├─ package-lock.json
├─ package.json
├─ public
│  ├─ favicon.ico
│  ├─ index.html
│  ├─ manifest.json
│  └─ robots.txt
├─ README.md
├─ src
│  ├─ App.css
│  ├─ App.js
│  ├─ App.test.js
│  ├─ assets
│  │  ├─ avatar.svg
│  │  ├─ chat-bg.png
│  │  ├─ HD-wallpaper-whatsapp-l-background-doodle-pattern-patterns.jpg
│  │  ├─ img1.jpg
│  │  ├─ img2.jpg
│  │  ├─ img3.jpg
│  │  ├─ img5.jpg
│  │  ├─ img6.jpg
│  │  └─ tutorialsdev.png
│  ├─ components
│  │  ├─ Button
│  │  │  └─ index.js
│  │  ├─ ChatArea
│  │  │  └─ index.js
│  │  ├─ ChatHeader
│  │  │  └─ index.js
│  │  ├─ CreateGroupModal
│  │  │  └─ index.js
│  │  ├─ HeaderUser
│  │  │  └─ index.js
│  │  ├─ Input
│  │  │  └─ index.js
│  │  ├─ MessageBubble
│  │  │  └─ index.js
│  │  ├─ MessageInput
│  │  │  └─ index.js
│  │  ├─ RightSidebar
│  │  │  └─ index.js
│  │  └─ Sidebar
│  │     └─ index.js
│  ├─ index.css
│  ├─ index.js
│  ├─ logo.svg
│  ├─ modules
│  │  ├─ Dashboard
│  │  │  └─ index.js
│  │  ├─ Form
│  │  │  └─ index.js
│  │  ├─ GroupChat
│  │  │  └─ index.js
│  │  └─ PersonalChat
│  │     └─ index.js
│  ├─ reportWebVitals.js
│  └─ setupTests.js
└─ tailwind.config.js

---

## 📝 GHI CHÚ

- Đảm bảo server đã chạy trước khi khởi động client
- Mặc định kết nối đến `http://localhost:8080`
```


```