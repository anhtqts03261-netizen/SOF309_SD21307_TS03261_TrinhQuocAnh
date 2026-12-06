# TEST PLAN — NHÀ HÀNG MARCEL — TUẦN 4

Trịnh Quốc Anh · Cập nhật 02/12/2026. Mốc Tuần 4 của thầy: 23–29/11/2026; đây là bản bổ sung ngày 02/12, không ghi lùi ngày thực hiện.

## 1. Mục tiêu và phạm vi

| Tầng | Công cụ | Số lượt | Nội dung xác nhận |
|---|---|---|---|
| Backend unit | JUnit 5 + Mockito | 70 | Controller đăng ký, đăng nhập, phân quyền, CRUD bàn nhà hàng; DAO giả lập |
| Hỗ trợ framework | JUnit | 3 | Lưu ảnh, giữ lỗi gốc, bỏ qua ảnh khi không có browser; WebDriver mock |
| Frontend thật | Selenium + TestNG | 12 | Đăng nhập nhiều bộ dữ liệu, đăng ký, HTML validation, thêm/đọc/sửa/xóa bàn nhà hàng |
| Backend tích hợp thật | HTTP + TestNG | 11 | HTTP request không qua form, dữ liệu lưu rồi đăng nhập, lỗi đầu vào và quyền admin |

Unit không chứng minh SQL thực thi đúng. HTTP kiểm tra lưu dữ liệu gián tiếp qua đăng nhập, chưa truy vấn SQL trực tiếp. Phạm vi này chưa bao phủ toàn bộ chức năng website, mọi màn hình/CSS, hiệu năng hoặc mọi đường tấn công bảo mật.

## 2. Bảng kế hoạch thực hiện

| Nhân lực | Thời hạn | Ngày bắt đầu | Ngày bàn giao | Phương thức | Phạm vi và công việc |
|---|---|---|---|---|---|
| Trịnh Quốc Anh | 1 buổi | 02/12/2026 | 02/12/2026 | Đọc source/JSP/SQL | Xác định đúng URL, tên field, rule và dữ liệu thử của dự án |
| Trịnh Quốc Anh | 1 buổi | 02/12/2026 | 02/12/2026 | JUnit + Mockito | Hồi quy 70 ca Controller, thêm 3 ca listener, định dạng code dễ trình bày |
| Trịnh Quốc Anh | 1 buổi | 02/12/2026 | 02/12/2026 | Selenium + TestNG | DataProvider, groups smoke/regression, CRUD với dependsOnMethods, ảnh lỗi |
| Trịnh Quốc Anh | 1 buổi | 02/12/2026 | 02/12/2026 | HTTP + TestNG | Kiểm tra server bằng POST/GET thật; assertion status/message/redirect |
| Trịnh Quốc Anh | Khi máy có web | Sau khi Tomcat/DB mở | Sau lần chạy thật | Chrome + DB thử | Chạy đủ 23 lượt web, giữ report/ảnh, cập nhật Actual/Status |
| Trịnh Quốc Anh | Sau khi có lỗi | Khi lỗi xuất hiện | Trước nộp | Retest + báo cáo | Phân biệt lỗi sản phẩm, dữ liệu và môi trường; sửa đúng nguyên nhân, giữ minh chứng |

## 3. Môi trường và dữ liệu

- JDK 21, Maven 3.9.9, Tomcat 11, SQL Server thử với database `QLNHAHANG_SmartRestaurant`.
- JUnit 5.10.2, Mockito 5.14.2, TestNG 7.10.2, Selenium **4.54.0** (Maven Central có bộ DevTools v158), Chrome. Compiler theo pom.xml của dự án.
- URL: `http://localhost:8080/PRO230_Restaurant_Management`. Maven tự tải thư viện và Selenium Manager hỗ trợ driver; không cần cài Selenium riêng.
- Chrome mở lớn; tắt lưu mật khẩu và cảnh báo password manager trong profile test. `-Dheadless=true` để chạy ẩn; `-DstepDelayMs=300` để quan sát thao tác chậm hơn.
- Thông số DB giữ theo project. Không dùng script khởi tạo để xóa DB đang có dữ liệu.

### Fixture cho đăng nhập

Trên **DB thử đã có schema**, mở SSMS chạy `database/TAO_TAI_KHOAN_TEST.sql` một lần. Script chỉ INSERT khi username chưa tồn tại, không đổi mật khẩu/quyền của tài khoản có sẵn. Nếu tên qa_* đã bị thay dữ liệu, sửa fixture trong DB thử cho khớp.

| Trường hợp | Username | Password | Trạng thái / expected |
|---|---|---|---|
| Đúng | qa_admin_w4 | Admin123! | Hoạt động, vào trang admin |
| Sai mật khẩu | qa_admin_w4 | Wrong123! | Báo lỗi |
| Chưa tồn tại | qa_unknown_w4 | Admin123! | Không tạo username này trong DB |
| Bị khóa | qa_locked_w4 | Admin123! | Không hoạt động, báo bị khóa |

Đăng ký sinh email/username/phone mới, giữ khách QA để đối chiếu; không tự xóa khách hoặc dữ liệu nhóm. CRUD chỉ dọn N/N_B do lượt đó tạo, dùng AfterClass(alwaysRun=true). Nếu web hỏng lúc dọn có thể còn bản ghi QA. Kiểm tra lại DB thử sau lần chạy.

## 4. Cách thực thi

| Lệnh | Phạm vi |
|---|---|
| `mvn test` | 73 JUnit; không cần web |
| `mvn -Pui verify` | 73 JUnit + 23 lượt TestNG (frontend và HTTP) |
| `mvn -Pui verify -Dtestng.suite=testng-frontend.xml` | 73 JUnit + 12 lượt frontend |
| `mvn -Pui verify -Dtestng.suite=testng-backend.xml` | 73 JUnit + 11 lượt HTTP |
| `mvn -Pui verify -Dtestng.suite=testng-smoke.xml` | JUnit + nhóm smoke TestNG |
| `mvn -Pui verify -Dtestng.suite=testng-demo-fail.xml` | JUnit + 1 ca cố ý failure để trình diễn ảnh lỗi |

Thêm `-DbaseUrl=URL_THỰC_TẾ`. Không chạy cờ skipTests hoặc dryrun khi nghiệm thu. Surefire dùng JUnit provider; Failsafe dùng TestNG provider. SampleControllerTest của template được giữ tham khảo và loại khỏi số nghiệp vụ.

Từng lớp UI dùng một Chrome. Login xóa cookie giữa các bộ dữ liệu. Suite chạy tuần tự. Luồng CRUD thêm → đọc → sửa → xóa; Celine còn kiểm tra ẩn/hiện. Nếu ca trước fail, ca sau SKIP theo dependency. Demo không nằm trong suite chính.

## 5. Tiêu chí vào, dừng và kết thúc

| Mốc | Điều kiện |
|---|---|
| Entry | /login mở được; DB thử đúng schema; fixture đúng; có JDK 21, Chrome, Internet lần đầu |
| Tạm dừng | Sai URL/context, DB không kết nối, tài khoản fixture sai, browser/driver không mở; giữ log và sửa môi trường |
| Exit unit | 73 lượt thực thi; 0 failures/errors/skipped |
| Exit web | 23 lượt thực thi trên đúng web; 0 failures/errors/skipped; cập nhật bảng Actual/Status |
| Listener | UI failure có ảnh PNG thật trong screenshots/ khi driver còn hoạt động; HTTP failure có trace/report |
| Minh chứng | JUnit: target/surefire-reports; TestNG: target/failsafe-reports; ảnh Chrome khi lỗi; commit đang trình bày |
| Demo | 1 assertion cố ý sai → failure; ảnh và report ghi nhãn demo, không báo thành bug website |

## 6. Kết quả và quản lý lỗi

Đã biên dịch và chạy 73 JUnit; chi tiết ở [KET_QUA.md](minh-chung-tuan4/KET_QUA.md). Dry-run chỉ kiểm tra provider, DataProvider và cấu hình suite; kết quả xanh của dry-run không phải PASS chức năng. Cần chạy web thật trên máy nhóm/bạn.

| Bug ID | Test ID / method | Dữ liệu và bước tái hiện | Mong đợi | Thực tế | Mức độ | Retest | Bằng chứng |
|---|---|---|---|---|---|---|---|
| Điền khi phát hiện | Theo TEST_CASES | Chép dữ liệu cụ thể của invocation | Theo đặc tả | URL/response/trace | Theo ảnh hưởng | Chưa chạy / đạt / chưa đạt | Report + ảnh nếu UI |

Đã sửa lỗi trình bày: LoginController có gán request.error nhưng login.jsp gốc chưa hiện thông báo. Bổ sung alert có c:out để Selenium/người dùng đọc được lỗi đăng nhập.
