package com.poly.sof309.ui.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {
    public LoginPage(WebDriver driver, String baseUrl) {
        super(driver, baseUrl);
    }

    public void open() {
        driver.get(baseUrl + "/login");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
    }

    public void login(String username, String password) {
        fill(By.name("username"), username);
        fill(By.name("password"), password);
        click(By.cssSelector("form button[type='submit']"));
    }

    public String error() {
        return text(By.cssSelector(".alert[role=alert]"));
    }

    public void waitForPath(String path) {
        wait.until(ExpectedConditions.urlToBe(baseUrl + path));
    }

    public String currentUrl() {
        return driver.getCurrentUrl();
    }
}
