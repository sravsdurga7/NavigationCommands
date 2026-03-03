package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class OrangeHRMContactPage {
    WebDriver driver;

    By contactSalesLink = By.linkText("Contact Sales");
    By fullName = By.name("FullName");
    By phoneNumber = By.name("Contact");
    By jobTitle = By.name("JobTitle");
    By country = By.name("Country");
    By noOfEmployees = By.name("NoOfEmployees");
    By email = By.name("Email");
    By messageBox = By.name("Comment");
    By submitButton = By.id("Form_getForm_action_submitForm");
    
    public OrangeHRMContactPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickContactSales() throws InterruptedException {
        driver.findElement(contactSalesLink).click();
        Thread.sleep(5000);
    }

    public void fillForm(String name, String phone, String title, String countryName, String empCount, String mail) throws InterruptedException {
        driver.findElement(fullName).sendKeys(name);
        driver.findElement(phoneNumber).sendKeys(phone);
        driver.findElement(email).sendKeys(mail);
        driver.findElement(jobTitle).sendKeys(title);
        
        new Select(driver.findElement(country)).selectByVisibleText(countryName);
        driver.findElement(noOfEmployees).sendKeys(empCount);
        Thread.sleep(2000);
    }

    public void enterMessage(String msg) {
        driver.findElement(messageBox).clear();
        driver.findElement(messageBox).sendKeys(msg);
    }

    public void takeScreenshot(String fileName) throws Exception {
        File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File destination = new File(fileName + ".png");
        // Using Java Standard Library to move file
        Files.move(source.toPath(), destination.toPath(), StandardCopyOption.REPLACE_EXISTING);
        System.out.println("Screenshot saved as: " + destination.getAbsolutePath());
    }
    public void submitForm() {
        driver.findElement(submitButton).click();
    }
}