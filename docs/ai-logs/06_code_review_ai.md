# Nhật ký AI: Code Review & Tối ưu Mã nguồn Kiểm thử (Tuần 6 - Y6)

* **Sinh viên:** Trịnh Quốc Anh (TS03261 – Lớp SD21307)
* **Dự án:** Smart Restaurant - Nhà hàng Marcel
* **Ngày thực hiện:** 06/12/2026

## 1. Ngữ cảnh & Mục tiêu
- Rà soát toàn bộ bộ mã kiểm thử trong `src/test/` (`LoginControllerTest, TableCrudControllerTest, ClientLoginControllerTest, ClientRegisterControllerTest, ScreenshotListenerTest, LoginTest, RegisterTest, CrudTest, BackendHttpTest, CiHeadlessSmokeTest`) để chuẩn bị hồ sơ điểm A cho Tuần 6 và bảo vệ Tuần 7.
- Đảm bảo không có code thừa, không dùng `Thread.sleep()` cứng làm chậm/flaky test, phân tách chuẩn Page Object Model (POM), và áp dụng đủ kỹ thuật TestNG (`@Parameters`, `@Optional`, `priority`, `@DataProvider`, Test Groups, `dependsOnMethods`, `ITestListener`).
- **Nguyên tắc bắt buộc:** Giữ nguyên 100% mã nguồn web trong `src/main/`.

## 2. Câu lệnh đã gửi cho AI (Prompt)
> "Hãy đóng vai QA Lead, review toàn bộ thư mục `src/test/` và các file `testng*.xml` của dự án Smart Restaurant - Nhà hàng Marcel. Chỉ ra các điểm cần tối ưu về Locator, Explicit Wait, cách tổ chức Test Groups/Parameters và đối chiếu với chuẩn bài giảng SOF309 mà không sửa đổi mã nguồn ứng dụng trong `src/main/`."

## 3. Kết quả do AI sinh ra (Raw Output)
- **Điểm đạt tốt:**
  - Bộ JUnit 5 cô lập DAO bằng Mockito, có `@ParameterizedTest`, `@CsvSource`, `assertThrows` và `@Timeout`.
  - Kiến trúc Selenium POM tách rõ `pages/` (Locator + hành động) và `tests/` (kịch bản + Assertion), dùng `WebDriverWait` (explicit wait) với `implicitlyWait(Duration.ZERO)`.
  - `ScreenshotListener` bắt cả `onTestFailure` và `onConfigurationFailure`, có bảo vệ giữ nguyên `AssertionError` gốc khi chụp ảnh lỗi.
- **Đề xuất bổ sung cho Tuần 5–6:**
  - Bổ sung minh họa trực tiếp `@Parameters`, `@Optional` và thuộc tính `priority` (Bài 6–8 SOF309) thông qua `CiHeadlessSmokeTest` và `testng-ci.xml` / `testng-tuan5.xml` mà không phá vỡ các lớp `LoginTest`, `RegisterTest`, `CrudTest`, `BackendHttpTest` hiện có.
  - Chuẩn hóa đầy đủ 6 file nhật ký AI (`01` đến `06`) trong `docs/ai-logs/`.

## 4. Chỉnh sửa của Sinh viên & Lý do sửa
- **Giữ nguyên các test cũ từ Tuần 1–4:** Không sửa đổi logic hay expected của các lớp test cũ; chỉ bổ sung thêm `CiHeadlessSmokeTest.java`, `testng-ci.xml`, `testng-tuan5.xml`.
- **Kiểm tra lại thông tin Git & Thành viên:** Cập nhật chuẩn tên, MSSV `TS03261`, lớp `SD21307`, email `anhtqts03261@gmail.com` và link repo `https://github.com/anhtqts03261-netizen/SOF309_SD21307_TS03261_TrinhQuocAnh` trong `docs/THANH_VIEN_VA_REPO.md` và script `DANG_GITHUB.cmd`.
- **Kiểm tra nguyên vẹn `src/main/`:** Xác nhận 0 dòng thay đổi trong `src/main/`.
