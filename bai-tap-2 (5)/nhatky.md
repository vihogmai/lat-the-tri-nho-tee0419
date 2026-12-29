# Nhật ký thực hiện: Lật Thẻ Trí Nhớ

Sinh viên: Vi Hồng Mai · MSSV: K235480106049 · Lớp: K59.KTP

## Công cụ sử dụng

| Công cụ | Dùng để | Địa chỉ |
|---|---|---|
| Claude | Xây dựng prompt từ ý tưởng | [claude.ai](https://claude.ai/) |
| Google AI Studio | Sinh mã nguồn và README.md, push lên GitHub | [aistudio.google.com](https://aistudio.google.com/) |
| GitHub | Lưu mã nguồn, nhật ký và ảnh chụp màn hình | [github.com](https://github.com/) |
| Android Studio | Pull mã nguồn, biên dịch APK, chạy ứng dụng | [developer.android.com/studio](https://developer.android.com/studio) |

## Bước 1. Ý tưởng và xây dựng prompt

**Ý tưởng:** game lật thẻ tìm cặp để rèn trí nhớ.

**Yêu cầu:** chạy offline, có 3 độ khó, đếm lượt và thời gian, chấm sao, lưu kỷ lục, giao diện tiếng Việt.

**Trao đổi với AI:** em gửi đề bài cho Claude và nhờ làm. Claude đề xuất ý tưởng, luật chơi và soạn prompt trong file [prompt-ai-studio.md](prompt-ai-studio.md).
Em điền họ tên, mã sinh viên, lớp rồi dán prompt vào AI Studio. Sau đó em nhờ Claude hướng dẫn đưa mã lên GitHub, biên dịch và sửa lỗi.
![Uploading image.png…]()

![Trao đổi xây dựng prompt](images/01-y-tuong-prompt.png)

**Prompt cuối cùng dùng trong AI Studio:**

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

## Bước 2. Sinh mã nguồn bằng Google AI Studio và đưa lên GitHub

Em dán prompt vào AI Studio, chọn **Build an Android app** và chờ sinh mã nguồn.

<img src="images/02-aistudio-sinh-code.png" width="600">

Sau 4 phút 24 giây, AI Studio (Gemini Helium) báo đã hoàn thành ứng dụng "Lật Thẻ Trí Nhớ", tạo README.md, build và chạy unit test thành công. Máy ảo trên trình duyệt hiển thị trang chủ với 3 độ khó, nút "Cách chơi" và thông tin tác giả.

<img src="images/02b-aistudio-hoan-thanh.png" width="600">

<img src="images/app-trang-chu.png" width="300">

### Push mã nguồn lên GitHub

Trong AI Studio, em mở mục **GitHub**, liên kết tài khoản `vihogmai` với repo `lat-the-tri-nho-tee0419` (nhánh `main`), rồi bấm **Push changes to GitHub** để đẩy mã nguồn lên.

<img src="images/03-push-github.png" width="600">

Kết quả: mã nguồn đã có trên repo Public https://github.com/vihogmai/lat-the-tri-nho-tee0419.

<img src="images/03b-repo-github.png" width="600">

## Bước 3. Biên dịch bằng Android Studio

Em clone repo về Android Studio và chờ Gradle Sync. Lần build đầu bị lỗi:

> Keystore file '...\debug.keystore' not found

<img src="images/04a-loi-keystore.png" width="600">

**Nguyên nhân:** file `debug.keystore` nằm trong `.gitignore` nên không có trên GitHub.

**Cách sửa** (theo hướng dẫn của Claude): trong `app/build.gradle.kts`, xóa dòng `signingConfig = signingConfigs.getByName("debugConfig")` ở khối `debug`, để Android Studio dùng khóa debug mặc định. Sau đó Sync lại và build thành công (BUILD SUCCESSFUL).

<img src="images/04-android-studio-build.png" width="600">

## Bước 4. Chạy thử ứng dụng

Thiết bị: máy ảo Medium Phone API 37.0 trong Android Studio.

**Trang chủ:** hiển thị 3 độ khó, nút "Cách chơi" và thông tin tác giả.

<img src="images/05-app-chay-tren-dien-thoai.png" width="300">

**Màn chơi (độ Dễ 3x4):** có số lượt lật, thời gian, số cặp đã tìm, nút "Về trang chủ" và "Chơi lại". Chạm vào thẻ thì thẻ lật lên hiện emoji.

<img src="images/app-dang-choi.png" width="300">

>  "Cách chơi"
> <img width="397" height="571" alt="image" src="https://github.com/user-attachments/assets/12fc3e28-dbe7-4cba-9321-c6c989e5b4c9" />


<img src="images/app-cach-choi.png" width="300">

## Kết quả

Ứng dụng "Lật Thẻ Trí Nhớ" biên dịch được bằng Android Studio và chạy trên máy ảo.

- Mã nguồn: https://github.com/vihogmai/lat-the-tri-nho-tee0419
