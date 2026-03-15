package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PaymentPage {
    private final WebDriver driver;
    private final String serviceName;

    private final By phoneInput = By.id("connection-phone");
    private final By sumInput = By.id("connection-sum");
    private final By emailInput = By.id("connection-email");
    private final By continueButton = By.xpath("//button[contains(text(),'Продолжить')]");

    public PaymentPage(WebDriver driver, String serviceName) {
        this.driver = driver;
        this.serviceName = serviceName;
    }

    public PaymentPage checkPlaceholders() {
        driver.findElement(phoneInput);
        driver.findElement(sumInput);
        driver.findElement(emailInput);
        return this;
    }

    public PaymentPage fillPhone(String phone) {
        driver.findElement(phoneInput).sendKeys(phone);
        return this;
    }

    public PaymentPage fillSum(String sum) {
        driver.findElement(sumInput).sendKeys(sum);
        return this;
    }

    public PaymentPage fillEmail(String email) {
        driver.findElement(emailInput).sendKeys(email);
        return this;
    }

    public PaymentFrame clickContinue() {
        driver.findElement(continueButton).click();
        return new PaymentFrame(driver);
    }
}