package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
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
                WebElement acceptCookieButton = waitForCookie.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(text(),'Принять')]")));
                acceptCookieButton.click();
                System.out.println("Баннер Cookie принят");
            } catch (Exception e) {
                System.out.println("Cookie баннера нет");
            }


            driver.findElement(By.xpath("//section[@class='pay']//h2"));
            System.out.println("Заголовок проверен");


            driver.findElement(By.xpath("//div[@class='pay__partners']//img"));
            System.out.println("Логотипы проверены");


            WebElement detailsLink = driver.findElement(By.linkText("Подробнее о сервисе"));
            detailsLink.click();
            System.out.println("Ссылка проверена");


            driver.navigate().back();
            Thread.sleep(2000);
            System.out.println("Возврат на главную страницу");


            WebElement phoneInput = driver.findElement(By.id("connection-phone"));
            phoneInput.sendKeys("297777777");
            System.out.println("Ввод номера");

            WebElement sumInput = driver.findElement(By.id("connection-sum"));
            sumInput.sendKeys("10.00");
            System.out.println("Ввод суммы");

            WebElement emailInput = driver.findElement(By.id("connection-email"));
            emailInput.sendKeys("test@example.com");
            System.out.println("Ввод email");

            WebElement continueButton = driver.findElement(By.xpath("//button[contains(text(),'Продолжить')]"));
            continueButton.click();
            System.out.println("Нажать кнопку продолжить");

        } catch (Exception e) {
            System.err.println("Тест не пройден: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (driver != null) {
                try {
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                driver.quit();
            }
        }
    }
}