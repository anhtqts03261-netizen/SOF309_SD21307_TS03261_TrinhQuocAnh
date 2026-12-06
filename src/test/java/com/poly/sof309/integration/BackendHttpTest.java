package com.poly.sof309.integration;

import static org.testng.Assert.*;

import org.testng.annotations.*;

import java.util.*;

/** Gửi HTTP tới web thật; không dùng Mockito, không phụ thuộc validation trình duyệt. */
public class BackendHttpTest {
    private HttpSessionClient web;
    private String baseUrl;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        baseUrl =
                System.getProperty("baseUrl", "http://localhost:8080/PRO230_Restaurant_Management")
                        .replaceAll("/+$", "");
        web = new HttpSessionClient(baseUrl);
    }

    private String newUsername() {
        return "qa_" + UUID.randomUUID().toString().replace("-", "").substring(0, 12);
    }

    private String newEmail() {
        return newUsername() + "@example.com";
    }

    private String newPhone() {
        return String.format(Locale.ROOT, "09%08d", new Random().nextInt(100000000));
    }

    @DataProvider(name = "taiKhoan")
    public Object[][] taiKhoan() {
        return new Object[][] {
            {"BE_LOGIN_01", "qa_admin_w4", "Admin123!", true, "/admin/dashboard"},
            {"BE_LOGIN_02", "qa_admin_w4", "Wrong123!", false, "Sai tên đăng nhập hoặc mật khẩu!"},
            {
                "BE_LOGIN_03",
                "qa_unknown_w4",
                "Admin123!",
                false,
                "Sai tên đăng nhập hoặc mật khẩu!"
            },
            {"BE_LOGIN_04", "qa_locked_w4", "Admin123!", false, "Tài khoản đã bị khóa!"}
        };
    }

    @Test(
            dataProvider = "taiKhoan",
            groups = {"backend", "smoke"},
            description = "HTTP kiểm tra đăng nhập đúng/sai/khóa tài khoản")
    public void testDangNhapHttp(
            String id, String username, String password, boolean valid, String expected)
            throws Exception {
        var response = web.post("/login", Map.of("username", username, "password", password));
        if (valid) web.expectRedirect(response, expected);
        else web.expectMessage(response, expected);
    }

    private Map<String, String> registration(String phone, String email) {
        return new HashMap<>(
                Map.of(
                        "fullName",
                        "QA Quoc Anh",
                        "phone",
                        phone,
                        "email",
                        email,
                        "password",
                        "Khach123!",
                        "confirmPassword",
                        "Khach123!"));
    }

    @Test(
            groups = {"backend", "smoke"},
            description = "BE_REG_01 - Lưu khách mới rồi đăng nhập qua HTTP")
    public void testDangKyDangNhapHttp() throws Exception {
        String phone = newPhone();
        web.expectRedirect(
                web.post("/client/register", registration(phone, newEmail())), "/client/login");
        web.expectRedirect(
                web.post("/client/login", Map.of("phone", phone, "password", "Khach123!")),
                "/client/home");
    }

    @DataProvider(name = "dangKySai")
    public Object[][] dangKySai() {
        return new Object[][] {
            {"BE_REG_02", "fullName", "", "Vui lòng nhập đầy đủ thông tin."},
            {"BE_REG_03", "phone", "", "Vui lòng nhập đầy đủ thông tin."},
            {"BE_REG_04", "confirmPassword", "Khach123@", "Mật khẩu xác nhận không khớp."}
        };
    }

    @Test(
            dataProvider = "dangKySai",
            groups = {"backend", "regression"},
            description = "Server từ chối trường bắt buộc rỗng/xác nhận sai")
    public void testDangKySaiHttp(String id, String field, String value, String expected)
            throws Exception {
        Map<String, String> data = registration(newPhone(), newEmail());
        data.put(field, value);
        web.expectMessage(web.post("/client/register", data), expected);
        web.expectMessage(
                web.post(
                        "/client/login",
                        Map.of("phone", data.get("phone"), "password", "Khach123!")),
                "Sai số điện thoại hoặc mật khẩu.");
    }

    @Test(
            groups = {"backend", "regression"},
            description = "BE_REG_05 - Trùng email phải bị chặn")
    public void testEmailTrungHttp() throws Exception {
        String email = newEmail();
        web.expectRedirect(
                web.post("/client/register", registration(newPhone(), email)), "/client/login");
        web.expectMessage(
                web.post("/client/register", registration(newPhone(), email)), "Email đã tồn tại.");
    }

    @Test(
            groups = {"backend", "regression"},
            description = "BE_REG_06 - Trùng điện thoại phải bị chặn")
    public void testPhoneTrungHttp() throws Exception {
        String phone = newPhone();
        web.expectRedirect(
                web.post("/client/register", registration(phone, newEmail())), "/client/login");
        web.expectMessage(
                web.post("/client/register", registration(phone, newEmail())),
                "Số điện thoại đã tồn tại.");
    }

    @Test(
            groups = {"backend", "smoke"},
            description = "BE_AUTH_01 - Khách chưa đăng nhập không xem được bàn admin")
    public void testChanAdminHttp() throws Exception {
        web.expectRedirect(web.get("/admin/table"), "/login");
    }
}
