# Kết quả JUnit tuần 2 — Smart Restaurant

Chạy thực tế ngày 15/11/2026 trên Linux, Temurin JDK 21.0.13, Maven 3.9.9.

| Lớp | Số lượt chạy | Failures | Errors | Skipped |
|---|---:|---:|---:|---:|
| ClientRegisterControllerTest | 27 | 0 | 0 | 0 |
| ClientLoginControllerTest | 8 | 0 | 0 | 0 |
| LoginControllerTest | 9 | 0 | 0 | 0 |
| TableCrudControllerTest | 26 | 0 | 0 | 0 |
| Tổng | 70 | 0 | 0 | 0 |

**BUILD SUCCESS.** Báo cáo gốc ở [minh-chung-junit/linux-2026-11-15](minh-chung-junit/linux-2026-11-15).

Kiểm tra controller thật với DAO/request/response/session mock; không truy cập SQL Server. Bốn lớp bao phủ 7 servlet: đăng ký khách, đăng nhập khách, đăng nhập nhân sự và thêm/xem/sửa/xóa bàn. Test mẫu authenticate được bỏ khỏi gói và CMD sẽ xóa đúng file mẫu đó trong repo.

70 PASS bao gồm ca mô tả lỗi hiện tại bằng assertThrows và ca kiểm tra giá trị chưa được validation. Không đồng nghĩa tất cả nghiệp vụ đúng hoặc web hết lỗi. Xem BUGS_TUAN2.md. 30 ca UI/tích hợp chưa thực thi; sinh viên cần chạy trên máy và cập nhật trạng thái/bằng chứng.

Lệnh tái hiện: `mvn clean test -Dtest=*ControllerTest`. Maven cấu hình javaagent Mockito để không phụ thuộc tự attach. Eclipse Run As JUnit Test dùng JDK 21; nếu bị lỗi attach, cấu hình VM argument theo hướng dẫn trong gói hoặc dùng CMD/Maven.

CMD đăng GitHub luôn chạy test lại trước khi đăng và lưu kết quả máy sinh viên trong `docs/minh-chung-junit/windows-latest`; không giả nhận kết quả Linux là kết quả Windows.
