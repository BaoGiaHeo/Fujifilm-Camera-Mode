# Giai đoạn 2 – LunaNOVA 1 và Night Shot

- LunaNOVA 1: dùng tối đa 8 luồng (nhân), chạy 6 tác vụ song song (trước là 8). Giảm tự động khi máy nóng.
- Night Shot: 3 s = 48 tấm, 5 s = 70 tấm, 10 s = 100 tấm (mục tiêu tối đa).
  Chụp dừng khi đủ số tấm HOẶC hết thời gian, tùy tốc độ cảm biến của máy.
- Night Shot ghép ảnh: giải mã + căn chỉnh các khung kế tiếp chạy song song (tối đa 6 tác vụ),
  ghép từng khung chia theo dải hàng ảnh trên tối đa 8 nhân. Thuật toán ghép giữ nguyên thứ tự khung.
- Hàng đợi chụp liên tiếp Night Shot / LunaNOVA tăng từ 2 lên 3 yêu cầu.
- Cập nhật unit test tương ứng.

Chưa làm trong gói này (sang giai đoạn sau):
- Sửa preview đen, zoom khựng, nút chụp chậm.
- Animation xử lý sau khi chụp (giống file HTML).
