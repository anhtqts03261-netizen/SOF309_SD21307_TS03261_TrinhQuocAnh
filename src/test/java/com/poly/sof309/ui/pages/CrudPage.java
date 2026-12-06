package com.poly.sof309.ui.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class CrudPage extends BasePage {
    public CrudPage(WebDriver driver, String baseUrl) {
        super(driver, baseUrl);
    }

    public void open() {
        driver.get(baseUrl + "/admin/table");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".grid")));
    }

    private WebElement find(String name) {
        for (WebElement card : driver.findElements(By.cssSelector(".table-card"))) {
            if (card.findElement(By.cssSelector(".table-number")).getText().equals(name))
                return card;
        }
        return null;
    }

    public boolean has(String name) {
        return find(name) != null;
    }

    public String details(String name) {
        return wait.until(d -> find(name)).getText();
    }

    public void create(String name) {
        driver.get(baseUrl + "/admin/table/add");
        fill(By.name("tableName"), name);
        fill(By.name("capacity"), "4");
        new Select(driver.findElement(By.name("status"))).selectByValue("EMPTY");
        click(By.cssSelector("form button[type='submit']"));
        wait.until(ExpectedConditions.urlToBe(baseUrl + "/admin/table"));
    }

    public void update(String oldName, String newName) {
        wait.until(d -> find(oldName)).findElement(By.cssSelector("a[href*='/edit?id=']")).click();
        fill(By.name("tableName"), newName);
        fill(By.name("capacity"), "6");
        fill(By.name("position"), "Tang 2 QA");
        new Select(driver.findElement(By.name("status"))).selectByValue("EMPTY");
        new Select(driver.findElement(By.name("isActive"))).selectByValue("true");
        click(By.cssSelector("form button[type='submit']"));
        wait.until(ExpectedConditions.urlToBe(baseUrl + "/admin/table"));
    }

    public void delete(String name) {
        WebElement card = wait.until(d -> find(name));
        card.findElement(By.cssSelector("a[href*='/delete?id=']")).click();
        wait.until(ExpectedConditions.alertIsPresent()).accept();
        wait.until(ExpectedConditions.stalenessOf(card));
        wait.until(d -> !has(name));
    }
}
