package org.example;


import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    private final WebDriver driver;

    private final By payTitle = By.xpath("//section[@class='pay']//h2");
    private final By paymentLogos = By.xpath("//div[@class='pay__partners']//img");
    private final By detailsLink = By.linkText("Подробнее о сервисе");
    private final By selectHeader = By.className("select__header");
    private final By selectList = By.className("select__list");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Проверка названия блока")
    public HomePage checkTitle() {
        driver.findElement(payTitle);
        return this;
    }

    @Step("Проверка наличия логотипов платёжных систем")
    public HomePage checkLogos() {
        driver.findElement(paymentLogos);
        return this;
    }

    @Step("Клик по ссылке 'Подробнее о сервисе'")
    public HomePage clickDetailsLink() {
        driver.findElement(detailsLink).click();
        return this;
    }

    @Step("Возврат на предыдущую страницу")
    public HomePage goBack() {
        driver.navigate().back();
        return this;
    }

    @Step("Выбор услуги")
    public PaymentPage selectService(String serviceName) {
        driver.findElement(selectHeader).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        wait.until(ExpectedConditions.visibilityOfElementLocated(selectList));

        driver.findElement(By.xpath("//li[contains(@class,'select__item')]//p[contains(@class,'select__option') and text()='" + serviceName + "']")).click();

        return new PaymentPage(driver, serviceName);
    }
}