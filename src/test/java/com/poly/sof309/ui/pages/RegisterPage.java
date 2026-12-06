package com.poly.sof309.ui.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class RegisterPage extends BasePage {
    public RegisterPage(WebDriver driver, String baseUrl) {
        super(driver, baseUrl);
    }

    public void open() {
        driver.get(baseUrl + "/client/register");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("fullName")));
    }

    public void register(
            String fullName, String phone, String email, String password, String confirmPassword) {
        fill(By.name("fullName"), fullName);
        fill(By.name("phone"), phone);
        fill(By.name("email"), email);
        fill(By.name("password"), password);
        fill(By.name("confirmPassword"), confirmPassword);
        click(By.cssSelector("form button:not([type='button'])"));
    }

    public String error() {
        return text(By.cssSelector(".alert-danger"));
    }

    public void waitForPath(String path) {
        wait.until(ExpectedConditions.urlToBe(baseUrl + path));
    }
}
