package com.poly.sof309.ui.tests;

import static org.testng.Assert.*;

import com.poly.sof309.ui.pages.LoginPage;

import org.testng.annotations.*;

public class LoginTest extends BaseUiTest {
    @DataProvider(name = "taiKhoan", parallel = false)
    public Object[][] taiKhoan() {
        return new Object[][] {
            {"UI_LOGIN_01", "qa_admin_w4", "Admin123!", true, "/admin/dashboard"},
            {"UI_LOGIN_02", "qa_admin_w4", "Wrong123!", false, "Sai tên đăng nhập hoặc mật khẩu!"},
            {
                "UI_LOGIN_03",
                "qa_unknown_w4",
                "Admin123!",
                false,
                "Sai tên đăng nhập hoặc mật khẩu!"
            },
            {"UI_LOGIN_04", "qa_locked_w4", "Admin123!", false, "Tài khoản đã bị khóa!"}
        };
    }

    @Test(
            dataProvider = "taiKhoan",
            groups = {"frontend", "smoke"},
            description = "Đăng nhập: đúng, sai mật khẩu, không tồn tại, bị khóa")
    public void testDangNhapNhieuDuLieu(
            String id, String username, String password, boolean valid, String expected) {
        driver.manage().deleteAllCookies();
        LoginPage page = new LoginPage(driver, baseUrl);
        page.open();
        page.login(username, password);
        if (valid) {
            page.waitForPath(expected);
            assertEquals(page.currentUrl(), baseUrl + expected, id);
        } else {
            assertTrue(page.error().contains(expected), id + ": phải báo đúng lỗi");
        }
    }
}
