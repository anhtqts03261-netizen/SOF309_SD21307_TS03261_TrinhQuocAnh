# Những điểm cần xử lý — chưa coi là đã sửa

| ID | Ca liên quan | Phát hiện từ mã/unit | Mong muốn / bước tiếp theo | Trạng thái |
|---|---|---|---|---|
| BUG_01 | UT_023–026 | Thiếu fullName/phone/email/password gây NPE tại isBlank | Kiểm tra null trước isBlank; phản hồi lỗi nhập liệu | Đã có unit tái hiện; chưa sửa |
| BUG_02 | UT_045–046, UI_021–022 | Capacity -1/0 vẫn được chuyển DAO | Nhóm xác nhận capacity > 0 rồi thêm validation và regression | Chờ xác nhận quy tắc |
| BUG_03 | UT_051–056, UT_061–064 | ID/capacity sai gây NumberFormatException | Bắt lỗi parse và trả thông báo phù hợp | Đã có unit tái hiện; chưa sửa |
| BUG_04 | UI_006–007 | Controller chưa kiểm tra định dạng email/phone | Xác nhận chuẩn rồi kiểm tra phía server; browser không đủ | Phát hiện qua đọc mã; UI chưa chạy |
| BUG_05 | UI_009,011,025,029 | DAO bắt lỗi ghi DB và chỉ in console; controller vẫn redirect | Truyền kết quả thất bại về Controller; kiểm tra UI và DB | Phát hiện qua đọc mã; chưa tái hiện SQL |

Unit test hiện trạng PASS chỉ có nghĩa phát hiện đúng hành vi đang có. Không sửa kỳ vọng cho phù hợp lỗi rồi tuyên bố web hết lỗi. Khi sửa production, cập nhật các ca hiện trạng thành kỳ vọng phản hồi lỗi thân thiện và chạy hồi quy.
