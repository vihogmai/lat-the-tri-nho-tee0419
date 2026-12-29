# Prompt dán vào Google AI Studio

Prompt đã dùng:

```text
Hãy tạo một ứng dụng Android native bằng Kotlin và Jetpack Compose (Material 3), tên "Lật Thẻ Trí Nhớ".

Ý TƯỞNG
Trò chơi lật thẻ tìm cặp giống nhau để rèn trí nhớ. Chạy hoàn toàn offline, không đăng nhập, không gọi API, không cần API key, không xin quyền nào. Hình trên thẻ dùng emoji.

MÀN HÌNH
1. Trang chủ: tên game, 3 nút chọn độ khó (Dễ: lưới 3x4, 6 cặp; Vừa: 4x4, 8 cặp; Khó: 4x5, 10 cặp), kỷ lục của từng độ khó, nút "Cách chơi".
2. Màn chơi: số lượt lật, thời gian (giây), số cặp đã tìm, lưới thẻ, nút "Chơi lại" và "Về trang chủ".
3. Hộp thoại chiến thắng: số lượt, thời gian, số sao, thông báo nếu lập kỷ lục mới, nút "Chơi lại" và "Trang chủ".

LUẬT CHƠI
- Thẻ được xáo ngẫu nhiên và úp xuống khi bắt đầu.
- Mỗi lượt lật 2 thẻ. Giống nhau thì giữ ngửa; khác nhau thì úp lại sau 0,8 giây.
- Trong lúc chờ úp lại, không cho lật thêm. Chạm lại thẻ đang ngửa thì bỏ qua.
- Đồng hồ bắt đầu từ lần lật đầu tiên, dừng khi tìm đủ cặp.
- Sao: số lượt <= số cặp + 3 được 3 sao; <= số cặp x 2 được 2 sao; còn lại 1 sao.
- Kỷ lục là ít lượt nhất; bằng lượt thì thời gian ngắn hơn. Lưu bằng SharedPreferences.

GIAO DIỆN
- Toàn bộ chữ bằng tiếng Việt. Màu tươi, thẻ bo góc, có hiệu ứng lật 3D.
- Hỗ trợ chế độ sáng và tối, màn hình dọc, mọi thẻ vừa trong màn hình điện thoại nhỏ.
- Xoay màn hình hoặc chuyển ứng dụng không làm mất ván đang chơi (dùng ViewModel).

YÊU CẦU MÃ NGUỒN
- Tách rõ phần logic game (ViewModel) và giao diện (Composable).
- Dự án phải mở và biên dịch được bằng Android Studio.
- Tạo file README.md bằng tiếng Việt: tên ứng dụng, ý tưởng, chức năng chính, cách chạy, và tác giả.
  Tác giả: Vi Hồng Mai, mã sinh viên K235480106049, lớp K59.KTP.
```
