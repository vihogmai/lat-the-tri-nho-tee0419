# 🃏 Lật Thẻ Trí Nhớ

Trò chơi Android lật thẻ tìm cặp giống nhau để rèn trí nhớ, chơi hoàn toàn offline.

> ** Ảnh 1:** ảnh đại diện (màn hình trang chủ của game)

<img src="images/app-trang-chu.png" width="300" alt="Trang chủ">

## 1. Ý tưởng
Một trò chơi nhỏ, dễ hiểu, giúp luyện khả năng ghi nhớ vị trí. Người chơi lật từng cặp thẻ emoji và cố tìm hết các cặp với ít lượt nhất. Ứng dụng không cần mạng, không đăng nhập và không xin quyền.

## 2. Chức năng chính
- Ba độ khó: Dễ (3x4, 6 cặp), Vừa (4x4, 8 cặp), Khó (4x5, 10 cặp)
- Đếm số lượt lật, thời gian và số cặp đã tìm
- Hiệu ứng lật thẻ 3D
- Chấm sao khi thắng
- Lưu kỷ lục cho từng độ khó, có nút xóa kỷ lục
- Nút chuyển giao diện sáng/tối ở trang chủ
- Giao diện tiếng Việt, hỗ trợ chế độ sáng và tối
- Giữ nguyên ván chơi khi xoay màn hình hoặc chuyển ứng dụng

## 3. Luật chơi
1. Chọn độ khó, các thẻ được xáo ngẫu nhiên và úp xuống.
2. Mỗi lượt lật 2 thẻ. Giống nhau thì giữ ngửa, khác nhau thì úp lại sau 0,8 giây.
3. Đồng hồ chạy từ lần lật đầu tiên và dừng khi tìm đủ cặp.

| Số sao | Điều kiện |
|---|---|
| ⭐⭐⭐ | Số lượt không quá số cặp + 3 |
| ⭐⭐ | Số lượt không quá số cặp x 2 |
| ⭐ | Các trường hợp còn lại |

Kỷ lục là ván có ít lượt nhất. Nếu bằng lượt, ván có thời gian ngắn hơn được chọn.

## 4. Giao diện ứng dụng

> **ảnh 2:** màn hình đang chơi (có vài thẻ đã lật)

<img src="images/app-dang-choi.png" width="300" alt="Đang chơi">

>  **ảnh 3:** hộp thoại chiến thắng (số sao, lượt, thời gian)
<img width="378" height="578" alt="image" src="https://github.com/user-attachments/assets/41daf43f-adf7-41f8-9363-b65a78e26153" />


<img src="images/app-chien-thang.png" width="300" alt="Chiến thắng">

> ** ảnh 4:** hộp thoại "Cách chơi"
<img width="397" height="571" alt="image" src="https://github.com/user-attachments/assets/d5fa7db1-81fb-4d98-8d92-1933dcd67f53" />


<img src="images/app-cach-choi.png" width="300" alt="Cách chơi">

## 5. Công nghệ sử dụng
| Thành phần | Công nghệ |
|---|---|
| Ngôn ngữ | Kotlin |
| Giao diện | Jetpack Compose, Material 3 |
| Quản lý trạng thái | ViewModel |
| Lưu dữ liệu | SharedPreferences |
| Sinh mã nguồn | Google AI Studio |
| Biên dịch | Android Studio |

## 6. Cách chạy
1. Clone repo này.
2. Mở thư mục dự án bằng Android Studio và chờ Gradle Sync xong.
3. Chọn điện thoại (đã bật Gỡ lỗi USB) hoặc máy ảo, Android 7.0 trở lên.
4. Bấm **Run**.

## 7. Nhật ký thực hiện
Quá trình từ ý tưởng đến sản phẩm được ghi trong [nhatky.md](nhatky.md).

## 8. Tác giả
- Họ tên: **Vi Hồng Mai**
- Mã sinh viên: **K235480106049**
- Lớp: **K59.KTP**
- Học phần: Phát triển ứng dụng trên thiết bị di động (Android), mã TEE0419
