# FujiFilm Mode 7.0.6 – Giai đoạn 1 + 2 + 3 (bản sửa lỗi)

## Giai đoạn 1 (dọn dẹp)
- Đổi tên app: FujiFilm Mode. Version 7.0.6.
- Cài đặt: bỏ mục Chụp đêm, mục Hiển thị/Giao diện (lưới điểm ảnh, chiều nút zoom, LCD texture,
  Simple mode, Left hand, nút chụp tùy chỉnh) và Sao lưu & Khôi phục. Các tuỳ chọn cũ được đưa về mặc định một lần.
- Workflow GitHub Actions tự build APK (.github/workflows/build-apk.yml).

## Giai đoạn 2 (LunaNOVA 1 / Night Shot)
- LunaNOVA 1: 8 luồng, 6 tác vụ song song. Hàng đợi chụp 3 yêu cầu.
- Night Shot: 3s=48, 5s=70, 10s=100 tấm (tối đa, dừng khi hết giờ). Ghép ảnh chạy song song (6 tác vụ giải mã/căn chỉnh, 8 nhân ghép).
- Night Shot: nếu bước AI (ONNX) lỗi hoặc quá hạn, vẫn lưu ảnh đã ghép thay vì mất ảnh.

## Sửa lỗi Phase 2
- Preview đen / đứng camera: tự khởi động lại camera (tối đa 3 lần) khi mất hình quá ~3 giây,
  chỉ khi không đang chụp hay xử lý ảnh.
- Nút chụp: không còn bỏ qua lần bấm khi đang zoom hoặc camera đang đồng bộ; chờ tối đa 1,2 giây rồi tự chụp.
- Zoom khựng: thôi tra cứu thông số camera ở mỗi lần vẽ lại (lặp ~30 lần/giây khi zoom).
- Màn hình xử lý kiểu file HTML cho LunaNOVA và Night Shot: vòng tròn %, tên bước
  (GHI 8 KHUNG → CĂN CHỈNH → LOẠI BÓNG MA → KHỬ NHIỄU → PHỤC HỒI CHI TIẾT), 8 ô khung hình, vạch quét;
  Night Shot có trời sao tím.
- Đã sửa lỗi phạm vi biến chẩn đoán LunaNova, log kích thước ảnh và kiểu Int/Float ở thanh kéo X-Half.

## Giai đoạn 3 (giao diện)
- Watermark: chỉ các watermark mẫu không phải Fujifilm (Xiaomi…) nhỏ lại ~24%. Watermark Fujifilm giữ nguyên kích thước cũ.
  Thanh KÍCH THƯỚC chỉnh rộng hơn (-6 … +4) cho các watermark không phải Fujifilm.
- X-Pro 3: thêm nút tròn nhỏ cạnh nút chụp (góc phải dưới). Bật thì thanh EV chuyển sang chỉnh LẤY NÉT, bấm lại để về EV.
- X Half Film: nút DATE nhỏ lại (72dp → 50dp); thêm màn hình phụ vuông nhỏ cạnh LCD (hiện ISO và mức pin).
- Việt hóa nhãn thanh chỉnh bộ lọc: Vùng sáng, Vùng tối, Màu Chrome, Độ bão hòa, Nhiệt độ màu, Sắc độ màu.

## Chưa làm (giai đoạn sau)
- Lỗi hiển thị watermark (cần ảnh chụp hoặc mô tả cụ thể).
- Bố cục 4 giao diện + hoa văn chi tiết, giả da.
- Cải tiến animation bộ lọc, thêm LUT .cube ("LUT của tôi"), chế độ phơi sáng lâu, nhận diện camera ẩn.
- Xuất file HTML.
