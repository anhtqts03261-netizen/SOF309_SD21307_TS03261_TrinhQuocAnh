# KẾ HOẠCH KIỂM THỬ SMART RESTAURANT — 100 TEST CASES

**Sinh viên:** Trịnh Quốc Anh — TS03261 — SD21307. Bản cập nhật ngày 15/11/2026.
**Mục tiêu:** Hoàn thiện tài liệu Y2 và unit test Controller tuần 2 (Y3); chứng minh đăng ký, đăng nhập và CRUD bàn, phân biệt lỗi dữ liệu với lỗi môi trường.
Lịch dưới đây là kế hoạch thực hiện/cập nhật, không phải xác nhận đã hoàn tất mọi hoạt động. Không gán công việc cho các bạn thuộc dự án Celine.

| Nhân lực | Thời hạn | Ngày bắt đầu | Ngày bàn giao | Phương thức | Phạm vi & nhiệm vụ chi tiết |
|---|---|---|---|---|---|
| Trịnh Quốc Anh | 1 ngày | 15/11/2026 | 15/11/2026 | Đọc mã, đối chiếu đặc tả | Rà soát servlet, DAO, entity, SQL và form; cập nhật SPECIFICATIONS; tách quy tắc hiện có với yêu cầu cần xác nhận. |
| Trịnh Quốc Anh | 1 ngày | 15/11/2026 | 15/11/2026 | AI hỗ trợ + rà soát thủ công | Cập nhật Test Plan, bảng 100 Test Cases, phân vùng tương đương và giá trị biên; lưu AI log. |
| Trịnh Quốc Anh | 1 ngày | 15/11/2026 | 15/11/2026 | JUnit 5, Mockito | 27 ca đăng ký UT_001–UT_027: bắt buộc, xác nhận, trùng dữ liệu, biên mật khẩu, ngoại lệ và form. |
| Trịnh Quốc Anh | 1 ngày | 15/11/2026 | 15/11/2026 | JUnit 5, Mockito | 8 ca khách UT_028–UT_035 và 9 ca nhân sự UT_036–UT_044: đúng/sai, session, khóa tài khoản, 5 vai trò, vai trò lạ. |
| Trịnh Quốc Anh | 1 ngày | 15/11/2026 | 15/11/2026 | JUnit 5, Mockito | 26 ca bàn UT_045–UT_070: thêm/xem/sửa/xóa, biên capacity, chặn SERVING, ID lỗi, các số đếm DAO. |
| Trịnh Quốc Anh | 1 ngày | 15/11/2026 | 15/11/2026 | Eclipse, Tomcat, SQL Server | Chạy 30 ca UI_001–UI_030 trên DB thử; chụp kết quả, kiểm tra bản ghi, ghi lỗi. Chưa thực thi trong môi trường đóng gói. |
| Trịnh Quốc Anh | Sau khi phát hiện lỗi | 15/11/2026 | Cập nhật theo kết quả thực tế | Theo dõi lỗi và hồi quy | Xác nhận quy tắc sức chứa/định dạng; tái hiện lỗi thiếu tham số, nuốt ngoại lệ DAO; sửa theo phê duyệt nhóm rồi chạy lại nhóm liên quan. |
| Trịnh Quốc Anh | Sau kiểm tra | 15/11/2026 | 15/11/2026 | Maven, GitHub | Chạy bộ 70 test trên JDK 21, giữ report, đăng mã test và tài liệu; nộp link commit. Nếu chưa đủ UI thì ghi rõ phần chưa chạy. |

## Phạm vi và chiến lược

| Phạm vi | Kỹ thuật | Tiêu chí đánh giá |
|---|---|---|
| Đăng ký khách | Phân vùng rỗng/trắng/hợp lệ/trùng/không khớp; độ dài 1,7,8,9,255,256,257 | Đối chiếu thông báo, số lần insert, entity và redirect. Không áp quy tắc mật khẩu Celine vào Restaurant. |
| Đăng nhập | Phân vùng tài khoản đúng/sai/khóa/vai trò | Session và redirect phải đúng; kiểm tra filter riêng bằng UI. |
| CRUD bàn | Biên -1,0,1,2 và giới hạn int; trạng thái EMPTY/RESERVED/SERVING | Kiểm tra argument DAO, model, redirect, không xóa SERVING. |
| Ngoại lệ | assertThrows cho null đăng ký, ID/capacity không parse được | Ghi nhận hiện trạng; không diễn giải lỗi 500 là hành vi đạt nghiệp vụ. |
| Timeout | @Timeout(2) mỗi test | Không treo quá 2 giây trong unit test; không phải cam kết hiệu năng website. |
| UI/tích hợp | Thử form, URL trực tiếp, DB và khóa ngoại | Có bằng chứng trước/sau, đúng dữ liệu, thông báo rõ. |

Ngoài phạm vi tuần 2: Selenium end-to-end, TestNG, tải đồng thời, kiểm thử thanh toán/đặt bàn toàn hệ thống, bảo mật chuyên sâu. Không dùng số 1.181 ca hay 15 lỗi của mẫu làm kết quả dự án này.

## Môi trường và dữ liệu
JDK 21, Maven 3.9.9, JUnit 5.10.2, Mockito 5.14.2, Surefire 3.2.5; Windows/Eclipse của sinh viên. Web dùng Tomcat phù hợp Servlet 6 và SQL Server QLNHAHANG_SmartRestaurant. Unit test không cần khởi động DB/Tomcat.
Mỗi ca UI dùng phone/email hoặc tên bàn thử riêng; kiểm tra dữ liệu nền trước khi chạy; dọn đúng bản ghi thử khi hoàn tất. Không dùng tài khoản thật/DB đang phục vụ.

## Điều kiện bắt đầu, tạm dừng và kết thúc

| Loại | Điều kiện |
|---|---|
| Entry | Import Maven thành công; JDK 21; tải được dependencies; đọc đặc tả và hiểu các ca hiện trạng. UI cần DB thử, tài khoản phù hợp và web chạy. |
| Suspension | Lỗi biên dịch/JDK/Mockito, thiếu DB cho UI, dữ liệu nền sai hoặc nguy cơ xóa nhầm dữ liệu; ghi nguyên nhân, chưa đánh dấu nghiệp vụ FAIL khi chỉ lỗi môi trường. |
| Resume | Khắc phục môi trường/dữ liệu; chạy lại ca bị ảnh hưởng. |
| Exit unit | 70 test, 0 failures, 0 errors, 0 skipped; BUILD SUCCESS; lưu report. Không tính test mẫu tự viết authenticate. |
| Exit UI | 30 ca đã có Actual Result, trạng thái và bằng chứng; lỗi nghiêm trọng được sửa hoặc ghi nhận rõ để giảng viên đánh giá. |
| Exit nộp bài | SPECIFICATIONS, TEST_PLAN, TEST_CASES, test Java, AI log, report và link commit có thật; không khai PASS UI chưa chạy. |

## Quản lý lỗi và bằng chứng
Mỗi lỗi ghi ID, ca liên quan, dữ liệu, bước tái hiện, mong đợi, thực tế, ảnh/log, mức độ, người xử lý và kết quả retest. Tham khảo BUGS_TUAN2.md; chưa ấn định số lỗi hoàn tất.
Maven ghi target/surefire-reports; CMD đăng chỉ chép báo cáo text sang docs/minh-chung-junit/windows-latest. Bộ hồ sơ giữ kết quả Linux riêng, không thay cho lần chạy Windows của Quốc Anh.
