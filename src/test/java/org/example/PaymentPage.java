package org.example;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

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

    @Step("Проверка наличия полей ввода")
    public PaymentPage checkPlaceholders() {
        driver.findElement(phoneInput);
        driver.findElement(sumInput);
        driver.findElement(emailInput);
        return this;
    }

    @Step("Ввод номера номера телефона:")
    public PaymentPage fillPhone(String phone) {
        driver.findElement(phoneInput).sendKeys(phone);
        return this;
    }

    @Step("Ввод суммы")
    public PaymentPage fillSum(String sum) {
        driver.findElement(sumInput).sendKeys(sum);
        return this;
    }

    @Step("Ввод email")
    public PaymentPage fillEmail(String email) {
        driver.findElement(emailInput).sendKeys(email);
        return this;
    }

    @Step("Нажатие кнопки продолжить")
    public PaymentFrame clickContinue() {
        driver.findElement(continueButton).click();
        return new PaymentFrame(driver);
    }
}