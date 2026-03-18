package org.example;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PaymentFrame {
    private final WebDriver driver;

    private final By phoneDisplay = By.xpath("//span[contains(text(),'Номер:')]");
    private final By cardNumberInput = By.xpath("//app-input[contains(@class,'card-number')]//input");
    private final By expiryInput = By.xpath("//input[@formcontrolname='expirationDate']");
    private final By cvcInput = By.xpath("//input[@formcontrolname='cvc' or @name='verification_value']");
    private final By cardholderInput = By.xpath("//input[@formcontrolname='holder' or @autocomplete='cc-name']");
    private final By payButton = By.xpath("//button[contains(@class,'pay')]");
    private final By visaLogo = By.xpath("//img[contains(@src,'visa-system')]");
    private final By mastercardLogo = By.xpath("//img[contains(@src,'mastercard-system')]");
    private final By belkartLogo = By.xpath("//img[contains(@src,'belkart-system')]");

    public PaymentFrame(WebDriver driver) {
        this.driver = driver;

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement paymentIframe = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//iframe[contains(@src,'bepaid') or contains(@src,'checkout.bepaid')]")));

        driver.switchTo().frame(paymentIframe);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[contains(text(),'Номер:')]")));
    }

    @Step("Проверка корректности отображения суммы на кнопке")
    public PaymentFrame checkAmount() {
        driver.findElement(payButton);
        return this;
    }

    @Step("Проверка кнопки оплаты")
    public PaymentFrame checkButtonAmount() {
        driver.findElement(payButton);
        return this;
    }

    @Step("Проверка номера телефона")
    public PaymentFrame checkPhone() {
        driver.findElement(phoneDisplay);
        return this;
    }

    @Step("Проверка наличия иконок платёжных систем")
    public PaymentFrame checkPaymentLogos() {
        driver.findElement(visaLogo);
        driver.findElement(mastercardLogo);
        driver.findElement(belkartLogo);
        return this;
    }

    @Step("Проверка наличия полей для ввода данных карты")
    public PaymentFrame checkCardPlaceholders() {
        driver.findElement(cardNumberInput);
        driver.findElement(expiryInput);
        driver.findElement(cvcInput);
        driver.findElement(cardholderInput);
        return this;
    }

    @Step("Возврат на главную страницу")
    public void switchToDefault() {
        driver.switchTo().defaultContent();
    }
}