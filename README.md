# LUAN DEV – BBS Assist v1.0

Ứng dụng Android Kotlin mẫu, không root. Accessibility Service chỉ thực hiện một lần chạm tại tâm màn hình khi người dùng trực tiếp nhấn nút trong ứng dụng.

## Giới hạn an toàn
- Không có vòng lặp tự động hoặc chế độ farm.
- Không chụp/đọc nội dung màn hình, không sửa bộ nhớ, không inject, không can thiệp mạng.
- Chỉ bật Accessibility nếu bạn hiểu quyền mà ứng dụng yêu cầu.
- Hãy kiểm tra điều khoản của trò chơi trước khi dùng công cụ hỗ trợ.

## Build
Cần Android SDK, Android Build Tools 35.x, JDK 17 hoặc 21 và Gradle tương thích với Android Gradle Plugin 8.7.3.
Mở thư mục này trong Android Studio, hoặc cấu hình SDK/Gradle trên môi trường build Android rồi chạy:

    gradle :app:assembleDebug

APK dự kiến: `app/build/outputs/apk/debug/app-debug.apk`

Lưu ý: gói Gradle trong Termux không tự động cung cấp Android SDK đầy đủ. Nếu build trực tiếp trong Termux, cần SDK platform 35 và build-tools 35.x được cài/cấu hình đúng.
