# PBL3 Mobile Shop

Đồ án xây dựng website bán điện thoại với giao diện React/Vite (`FE/`), API Spring Boot (`BE/`) và MySQL. Dataset SQL và ảnh sản phẩm chỉ dùng nội bộ, không công khai trên Git.

## Kiến trúc dự án

```text
PBL3_Reactjs/
├── FE/
│   └── src/
│       ├── pages/            # Trang người dùng và quản trị
│       ├── components/       # Thành phần giao diện
│       ├── services/         # Gọi API
│       ├── redux-toolkit/    # Trạng thái dùng chung
│       └── routers/          # Điều hướng
├── BE/
│   ├── src/main/java/com/devteria/demo03/
│   │   ├── controller/       # REST API
│   │   ├── service/          # Xử lý nghiệp vụ
│   │   ├── responsitory/     # Truy cập MySQL
│   │   ├── entity/           # Ánh xạ bảng
│   │   └── configuration/    # Bảo mật và cấu hình
│   └── database/             # Dataset riêng, không đưa lên Git
├── ANH01/                    # Ảnh sản phẩm riêng, không đưa lên Git
├── .env.example              # Mẫu cấu hình
└── start-*.ps1               # Script chạy ứng dụng
```

## Kiến trúc hệ thống

```mermaid
flowchart LR
    U["Người dùng / trình duyệt"] --> FE["React + Vite"]
    FE -->|"/api qua Vite proxy"| BE["Spring Boot REST API<br/>Spring Security + JWT"]
    BE --> DB[(MySQL)]
    BE --> IMG["Ảnh sản phẩm ANH01/"]
    FE -->|"Chuyển hướng thanh toán"| VNPAY["VNPay sandbox"]
    VNPAY -->|"Trả kết quả qua trình duyệt"| BE
```

Backend xử lý yêu cầu theo luồng `controller → service → responsitory → MySQL`. Thanh toán VNPay chỉ hoạt động khi cấu hình thông tin sandbox trong `.env.local`.

## Chạy chương trình

Yêu cầu: Node.js 20+, npm, JDK 17+, Maven 3.9+ và MySQL 8.

1. Tạo database MySQL `quanlybanhang03` và nhập dataset được cung cấp riêng. Backend kiểm tra schema khi khởi động nên cần database đã có đủ bảng. Dataset cục bộ nằm trong `BE/database/` và ảnh trong `ANH01/`; hai thư mục này được bỏ qua bởi Git.
2. Mở **PowerShell** tại thư mục gốc. Nếu chưa có `.env.local`, chạy `Copy-Item .env.example .env.local`. Mở `.env.local`, điền `DB_USERNAME`, `DB_PASSWORD` và `JWT_SIGNER_KEY` (tối thiểu 64 ký tự). Nếu đổi `SERVER_PORT`, cập nhật `VITE_API_TARGET` theo cùng cổng.
3. Mở hai terminal tại thư mục gốc và chạy:

   **Backend**

   ```powershell
   powershell -NoProfile -ExecutionPolicy Bypass -File .\start-backend.ps1
   ```

   **Frontend**

   ```powershell
   powershell -NoProfile -ExecutionPolicy Bypass -File .\start-frontend.ps1
   ```

Mở `http://localhost:5173` để sử dụng. Backend chạy ở cổng `SERVER_PORT` trong `.env.local` (mặc định 8080).
