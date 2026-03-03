package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class GoogleSearchPage {
    WebDriver driver;

    By searchBox = By.name("q");

    public GoogleSearchPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterSearchText(String text) throws InterruptedException {
        driver.findElement(searchBox).sendKeys(text + Keys.ENTER);
        Thread.sleep(4000); // Frequent sleep to avoid bot detection
    }

    public void navigateBack() throws InterruptedException {
        driver.navigate().back();
        Thread.sleep(3000);
    }

    public void navigateForward() throws InterruptedException {
        driver.navigate().forward();
        Thread.sleep(3000);
    }
}