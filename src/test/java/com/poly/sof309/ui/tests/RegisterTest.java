package com.poly.sof309.ui.tests;

import static org.testng.Assert.*;

import com.poly.sof309.ui.pages.RegisterPage;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.annotations.Test;

public class RegisterTest extends BaseUiTest {
    @Test(
            groups = {"frontend", "smoke"},
            description = "UI_REG_01 - Đăng ký và đăng nhập khách mới")
    public void testDangKyThanhCong() {
        String phone = newPhone();
        RegisterPage page = new RegisterPage(driver, baseUrl);
        page.open();
        page.register("QA Quoc Anh", phone, newEmail(), "Khach123!", "Khach123!");
        page.waitForPath("/client/login");
        driver.findElement(By.name("phone")).sendKeys(phone);
        driver.findElement(By.name("password")).sendKeys("Khach123!");
        driver.findElement(By.cssSelector("form button")).click();
        new WebDriverWait(driver, java.time.Duration.ofSeconds(15))
                .until(ExpectedConditions.urlToBe(baseUrl + "/client/home"));
        assertEquals(driver.getCurrentUrl(), baseUrl + "/client/home");
    }

    @Test(
            groups = {"frontend", "regression"},
            description = "UI_REG_02 - Xác nhận mật khẩu sai")
    public void testXacNhanSai() {
        driver.manage().deleteAllCookies();
        RegisterPage page = new RegisterPage(driver, baseUrl);
        page.open();
        page.register("QA Quoc Anh", newPhone(), newEmail(), "Khach123!", "Khach123@");
        assertTrue(page.error().contains("Mật khẩu xác nhận không khớp."));
    }

    @Test(
            groups = {"frontend", "regression"},
            description = "UI_REG_03 - Email đã đăng ký")
    public void testEmailTrung() {
        String email = newEmail();
        RegisterPage page = new RegisterPage(driver, baseUrl);
        page.open();
        page.register("QA Quoc Anh", newPhone(), email, "Khach123!", "Khach123!");
        page.waitForPath("/client/login");
        page.open();
        page.register("QA Quoc Anh", newPhone(), email, "Khach123!", "Khach123!");
        assertTrue(page.error().contains("Email đã tồn tại."));
    }

    @Test(
            groups = {"frontend", "regression"},
            description = "UI_HTML_01 - Họ tên là trường bắt buộc")
    public void testHtmlBatBuocHoTen() {
        new RegisterPage(driver, baseUrl).open();
        WebElement input = driver.findElement(By.name("fullName"));
        assertEquals(
                ((JavascriptExecutor) driver)
                        .executeScript("return arguments[0].checkValidity();", input),
                false);
    }
}
