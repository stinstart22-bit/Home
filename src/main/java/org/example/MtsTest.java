package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class MtsTest {
    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
            driver.get("https://www.mts.by");

            try {
                WebDriverWait waitForCookie = new WebDriverWait(driver, Duration.ofSeconds(3));
                waitForCookie.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(text(),'Принять')]"))).click();
            } catch (Exception e) {

            }

            HomePage homePage = new HomePage(driver);

            homePage.checkTitle();

            homePage.checkLogos();

            homePage.clickDetailsLink();

            homePage.goBack();

            String[] services = {"Услуги связи", "Домашний интернет", "Рассрочка", "Задолженность"};

            for (String service : services) {
                PaymentPage paymentPage = homePage.selectService(service);
                paymentPage.checkPlaceholders();
            }

            PaymentPage connectionPage = homePage.selectService("Услуги связи");
            connectionPage
                    .fillPhone("297777777")
                    .fillSum("10.00")
                    .fillEmail("test@example.com");

            PaymentFrame paymentFrame = connectionPage.clickContinue();

            paymentFrame
                    .checkAmount()
                    .checkButtonAmount()
                    .checkPhone()
                    .checkPaymentLogos()
                    .checkCardPlaceholders();


            paymentFrame.switchToDefault();

        } catch (Exception e) {
            System.err.println("Тест не выполнен: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}