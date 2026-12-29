# Lật Thẻ Trí Nhớ

Ứng dụng Android native hoàn chỉnh viết bằng **Kotlin** và **Jetpack Compose (Material 3)**, hoạt động **hoàn toàn offline**, không cần đăng nhập, không gọi API/mạng, không sử dụng API key và không yêu cầu quyền Android.

## Ý tưởng

**Lật Thẻ Trí Nhớ** là trò chơi tìm cặp thẻ giống nhau giúp người chơi rèn luyện khả năng tập trung và ghi nhớ ngắn hạn. Giao diện được thiết kế theo phong cách board game ấm áp, hiện đại với phông chữ hỗ trợ đầy đủ dấu tiếng Việt (`Nunito` và `Be Vietnam Pro`), hỗ trợ cả **Light Theme** và **Dark Theme**, tối ưu cho màn hình dọc và hiển thị gọn gàng trên cả màn hình nhỏ (`360dp` width).

## Chức năng chính

- **Trang chủ**
  - Hiển thị tên ứng dụng **Lật Thẻ Trí Nhớ**, hình minh họa chủ đề và nút chuyển đổi giao diện Sáng/Tối.
  - 3 mức độ chơi:
    - **Dễ**: lưới `3×4` (6 cặp)
    - **Vừa**: lưới `4×4` (8 cặp)
    - **Khó**: lưới `4×5` (10 cặp)
  - Hiển thị kỷ lục tốt nhất của từng độ khó (số lượt ít nhất và thời gian tính bằng giây, hoặc `"Chưa có kỷ lục"`).
  - Nút **Xóa kỷ lục** (khi đã có kỷ lục) kèm hộp thoại xác nhận.
  - Nút **Cách chơi** mở hộp thoại hướng dẫn ngắn gọn.
- **Màn chơi**
  - Thanh thông tin trực quan gồm: **Lượt lật**, **Thời gian (giây)** và **Cặp thẻ** đã tìm (ví dụ: `3/6`).
  - Lưới thẻ co giãn tự động bằng `BoxWithConstraints` đảm bảo toàn bộ thẻ và nút điều khiển luôn nằm gọn trong màn hình mà không bị tràn hoặc cắt.
  - Hiệu ứng **lật thẻ 3D** mượt mà bằng `graphicsLayer` (`rotationY` và `cameraDistance`).
  - Bộ đếm thời gian chính xác theo mốc timestamp (`SystemClock.elapsedRealtime()`), bắt đầu từ lần lật đầu tiên, tự tạm dừng khi ứng dụng chuyển xuống nền và dừng ngay khi hoàn thành ván.
  - Nút **Chơi lại** và **Về trang chủ** (hỗ trợ cả nút Back hệ thống).
- **Luật chơi & lưu kỷ lục**
  - Mỗi ván chọn ngẫu nhiên `N` biểu tượng emoji khác nhau (6, 8 hoặc 10), nhân đôi, xáo trộn và úp toàn bộ.
  - Mỗi lượt mở tối đa 2 thẻ; bỏ qua khi chạm thẻ đang ngửa hoặc đã ghép đúng.
  - Nếu 2 thẻ khác nhau: tăng lượt lật, tạm khóa tương tác và tự úp lại sau `0,8 giây` (`800ms`).
  - Đánh giá sao sau khi chiến thắng (`pairs` = số cặp, `moves` = số lượt):
    - `moves <= pairs + 3` → **3 sao**
    - `moves <= pairs * 2` → **2 sao**
    - Các trường hợp còn lại → **1 sao**
  - Lưu kỷ lục offline bằng `SharedPreferences`: ưu tiên ít lượt nhất; nếu bằng lượt sẽ ưu tiên thời gian ngắn hơn.
- **Hộp thoại chiến thắng (`WinDialog`)**
  - Hiển thị số lượt, thời gian (giây), số sao đạt được (1–3 sao có hoạt ảnh).
  - Hiển thị huy hiệu **"Kỷ lục mới!"** khi người chơi phá kỷ lục cũ.
  - Nút **Chơi lại** và **Trang chủ**.

## Kiến trúc mã nguồn

```text
app/src/main/java/com/example/
├── MainActivity.kt                  # Entry point, edge-to-edge, LifecycleObserver & state routing
├── model/
│   └── GameModels.kt                # CardItem, Difficulty, GameRecord, GameUiState, calculateStars
├── data/
│   └── RecordStorage.kt             # Lưu/đọc kỷ lục và tùy chọn giao diện bằng SharedPreferences
├── viewmodel/
│   └── GameViewModel.kt             # StateFlow<GameUiState>, logic game, timer chính xác, ViewModelFactory
└── ui/
    ├── theme/
    │   ├── Color.kt                 # Bảng màu Light/Dark & màu ngữ nghĩa của trò chơi
    │   ├── Type.kt                  # Typography (Nunito & Be Vietnam Pro)
    │   └── Theme.kt                 # LatTheTriNhoTheme & LocalGameColors
    ├── components/
    │   ├── MemoryCard.kt            # Thẻ bài lật 3D (graphicsLayer + rotationY + cameraDistance)
    │   └── Dialogs.kt               # WinDialog, HowToPlayDialog, ResetRecordsDialog
    └── screens/
        ├── HomeScreen.kt            # Trang chủ chọn độ khó, xem kỷ lục & hướng dẫn
        └── GameScreen.kt            # Màn chơi với HUD & lưới thẻ thích ứng
```

## Cách mở và build APK bằng Android Studio

1. **Mở dự án**: Khởi động **Android Studio** (bản hiện đại hỗ trợ Gradle Kotlin DSL & JDK 11+), chọn **Open** và trỏ tới thư mục gốc của dự án.
2. **Đồng bộ Gradle**: Chờ Android Studio tự động tải dependencies và sync `build.gradle.kts` / `settings.gradle.kts` (chỉ cần internet lần đầu khi tải thư viện Android/Compose; ứng dụng khi chạy hoàn toàn offline).
3. **Chạy thử**: Chọn thiết bị thật hoặc máy ảo (Android 7.0 / API 24 trở lên) và nhấn **Run** (`Shift + F10`).
4. **Build file APK**:
   - Trên thanh menu chọn **Build** → **Build Bundle(s) / APK(s)** → **Build APK(s)** (hoặc chạy `./gradlew assembleDebug` trong Terminal).
   - File APK xuất ra tại: `app/build/outputs/apk/debug/app-debug.apk`.

## Tác giả

Tác giả: Vi Hồng Mai, mã sinh viên K235480106049, lớp K59.KTP.
