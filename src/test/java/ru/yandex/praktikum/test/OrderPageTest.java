package ru.yandex.praktikum.tests;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import ru.yandex.praktikum.pageobject.MainPage;
import ru.yandex.praktikum.pageobject.OrderPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderPageTest {

    private WebDriver driver;
    private MainPage mainPage;
    private OrderPage orderPage;

    // Настройка перед каждым тестом
    @BeforeEach
    public void setUp() {
        // Убедись, что путь к chromedriver прописан в системных переменных или укажи его явно:
        // System.setProperty("webdriver.chrome.driver", "путь/к/chromedriver");
        driver = new ChromeDriver();
        mainPage = new MainPage(driver);
        orderPage = new OrderPage(driver);
    }

    // Закрытие браузера после каждого теста
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // Параметризованный тест для заказа самоката
    @ParameterizedTest
    @CsvSource({
            "Иван, Иванов, ул. Ленина 1, Щелковская, 79991112233, 20.05.2026, сутки, Тестовый заказ 1",
            "Петр, Петров, ул. Мира 10, Кутузовская, 79994445566, 21.05.2026, трое суток, Тестовый заказ 2"
    })
    public void testSuccessfulOrder(
            String firstName, String lastName, String address, String metro,
            String phone, String date, String period, String commentText) {

        mainPage.open();
        mainPage.clickOrderTop();

        orderPage.setFirstName(firstName);
        orderPage.setLastName(lastName);
        orderPage.setAddress(address);
        orderPage.selectMetroStation(metro);
        orderPage.setPhone(phone);
        orderPage.clickNext();

        orderPage.setDate(date);
        orderPage.selectRentalPeriod(period);
        orderPage.chooseColorBlack();
        orderPage.setComment(commentText);

        orderPage.clickOrder();
        System.out.println(driver.findElements(By.xpath("//*")).size());
        orderPage.confirmOrder();

        assertTrue(orderPage.isOrderSuccessDisplayed());
    }
}