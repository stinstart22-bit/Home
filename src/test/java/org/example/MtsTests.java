package org.example;

import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

@Epic("Онлайн пополнение без комиссии")
@Feature("Оплата услуг")
@DisplayName("Тесты онлайн пополнения без комиссии")
public class MtsTests {
    private static WebDriver driver;

    @BeforeAll
    @Description("Инициализация перед тестами")
    @Step("Открыть браузер")
    public static void setUp() {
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
    }

    @Test
    @DisplayName("Проверка блока онлайн пополнение без комиссии")
    @Description("Проверка заголовка и логотипа")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Проверка главной страницы")
    public void testHomePage() {
        HomePage homePage = new HomePage(driver);
        homePage.checkTitle();
        homePage.checkLogos();
    }

    @Test
    @DisplayName("Проверка ссылки 'Подробнее о сервисе'")
    @Description("Клик по ссылке и возврат на главную страницу")
    @Severity(SeverityLevel.NORMAL)
    @Story("Перемешение")
    public void testDetailsLink() {
        HomePage homePage = new HomePage(driver);
        homePage.clickDetailsLink();
        homePage.goBack();
    }

    @Test
    @DisplayName("Проверка полей услуг")
    @Description("Проверка полей ввода для всех услуг")
    @Severity(SeverityLevel.NORMAL)
    @Story("Проверка формы")
    public void testAllServicesPlaceholders() {
        HomePage homePage = new HomePage(driver);
        String[] services = {"Услуги связи", "Домашний интернет", "Рассрочка", "Задолженность"};

        for (String service : services) {
            PaymentPage paymentPage = homePage.selectService(service);
            paymentPage.checkPlaceholders();
        }
    }

    @Test
    @DisplayName("Проверка оплаты услуги связи")
    @Description("Заполнение формы и оплаты")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Оплата услуг связи")
    public void testConnectionServicePayment() {
        HomePage homePage = new HomePage(driver);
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
    }

    @AfterAll
    @Description("Закрытие браузера после прохождения тестов")
    @Step("Завершение")
    public static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}