# AI log tuần 2 — Trịnh Quốc Anh

Ngày cập nhật: 15/11/2026.

## Yêu cầu của người dùng
Làm dự án Quốc Anh, đầy đủ CMD, sửa Test Plan và Test Cases thành bảng như mẫu; có nhiều dữ liệu đúng/sai để trình bày trước giảng viên.

## Prompt triển khai
Đọc servlet/DAO/entity/SQL thực tế của Smart Restaurant. Viết JUnit 5 kiểm tra Controller thật, mock DAO và request/response/session. Dùng ParameterizedTest, CsvSource, assertThrows và Timeout. Bao phủ đăng ký, đăng nhập khách/nhân sự, CRUD bàn; không áp quy tắc Celine vào Restaurant. Phân biệt ca mô tả hiện trạng có lỗi và ca nghiệm thu nghiệp vụ. Viết bảng Test Plan có nhân lực, lịch, phương thức, nhiệm vụ; Test Cases có tiền điều kiện, bước, data, mong đợi, trạng thái và mapping method. Không ghi PASS thủ công chưa chạy.

## Sản phẩm và kiểm chứng
4 lớp test, 70 lần chạy; 100 dòng Test Cases gồm 30 ca UI chưa chạy. Bỏ SampleControllerTest giả lập authenticate. CI dùng JDK 21 theo pom. Xem KET_QUA_JUNIT_TUAN2.md và báo cáo Surefire để biết kết quả thực thi thực tế.

## Rà soát cần sinh viên thực hiện
Đọc từng assertion và đặc tả, tự chạy lại trên Eclipse, thử UI/DB, lưu bằng chứng, xác nhận các quy tắc chưa có. AI không xác nhận web/SQL hoạt động chỉ từ unit mock.
