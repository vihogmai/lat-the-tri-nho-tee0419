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
[Ghi thêm những gì bạn hỏi lại hoặc chỉnh sửa, nếu có]

![Trao đổi xây dựng prompt](images/01-y-tuong-prompt.png)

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

Clone repo về, chờ Gradle Sync, build file APK.
[Lỗi gặp phải và cách sửa, nếu có]

![Build trong Android Studio](images/04-android-studio-build.png)

## Bước 4. Chạy thử ứng dụng

Thiết bị: [tên điện thoại hoặc máy ảo, phiên bản Android]

[Kết quả thử: lật thẻ, thắng ván, lưu kỷ lục, xoay màn hình]

![Ứng dụng đang chạy](images/05-app-chay-tren-dien-thoai.png)
