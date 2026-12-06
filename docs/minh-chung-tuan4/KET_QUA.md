# Kết quả kiểm chứng — 02/12/2026

Nguồn ban đầu: commit `e02119ec428de53022faf32a7afd5005a47d67c7` của repository tương ứng; bản ZIP có các cập nhật Tuần 4 mô tả trong Test Plan.

## JUnit thực thi trên Linux / JDK 21

| Class | Tests | Failures | Errors | Skipped |
|---|---|---|---|---|
| com.poly.sof309.support.ScreenshotListenerTest | 3 | 0 | 0 | 0 |
| controller.LoginControllerTest | 9 | 0 | 0 | 0 |
| controller.admin.TableCrudControllerTest | 26 | 0 | 0 | 0 |
| controller.client.ClientLoginControllerTest | 8 | 0 | 0 | 0 |
| controller.client.ClientRegisterControllerTest | 27 | 0 | 0 | 0 |
| **Tổng** | **73** | **0** | **0** | **0** |

Các TXT đi kèm là report thực. Test Controller mock DAO; ba test listener mock WebDriver. Byte PNG dùng trong unit listener không phải ảnh Chrome thật.

`mvn package`: **BUILD SUCCESS**; mã ứng dụng và test biên dịch, WAR đóng gói thành công. Selenium 4.54.0 / TestNG 7.10.2 / JUnit 5.10.2 / Mockito 5.14.2. Windows launcher được chuẩn bị trong ZIP; chưa thực thi trên Windows tại môi trường này.

## Kiểm tra cấu hình TestNG — không phải kết quả chức năng

- Suite chính được phát hiện đủ 23 lượt: 12 frontend và 11 HTTP backend.
- Đã kiểm tra các suite frontend/backend/smoke/demo riêng và thứ tự phụ thuộc bằng dry-run. Demo ở dry-run không thực thi assertion nên không đỏ; khi chạy thật, demo phải có 1 failure assertion.
- Dry-run bỏ qua thân test và setup. Dù output ghi 0 failures, **không được dùng làm PASS của web**. Không đính kèm XML/HTML dry-run vào minh chứng nghiệm thu.
- Chưa có Tomcat + SQL Server của người dùng ở môi trường này; UI/HTTP thật cần chạy trên máy từng bạn với DB thử đúng dữ liệu.
- Chạy thật bằng `mvn -Pui verify` (không có testng.mode.dryrun), mở target/failsafe-reports và ảnh screenshots nếu có lỗi, rồi cập nhật TEST_CASES.
