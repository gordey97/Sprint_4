package ru.praktikum.scooter.tests;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import ru.praktikum.scooter.pageobject.HomePage;
import ru.praktikum.scooter.pageobject.OrderPage;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class OrderTest extends BaseTest {
    private final boolean clickTopButton;
    private final String name;
    private final String surname;
    private final String address;
    private final String metroStation;
    private final String phone;
    private final String deliveryDate;
    private final String rentPeriod;
    private final String scooterColour;
    private final String comment;

    public OrderTest(boolean clickTopButton, String name, String surname, String address, String metroStation,
                     String phone, String deliveryDate, String rentPeriod, String scooterColour, String comment) {
        this.clickTopButton = clickTopButton;
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.metroStation = metroStation;
        this.phone = phone;
        this.deliveryDate = deliveryDate;
        this.rentPeriod = rentPeriod;
        this.scooterColour = scooterColour;
        this.comment = comment;
    }

    @Parameterized.Parameters(name = "Заказ через кнопку сверху: {0}")
    public static Object[][] getOrderData() {
        return new Object[][]{
                {true, "Иван", "Иванов", "Москва, Ленина 1", "Сокольники", "+79991234567", getDate(2), "сутки", "black", "Позвонить за час"},
                {false, "Пётр", "Петров", "Москва, Тверская 10", "Черкизовская", "+79997654321", getDate(3), "двое суток", "grey", "Оставить у подъезда"}
        };
    }

    @Test
    public void orderCanBeCreatedWithCorrectData() {
        HomePage homePage = new HomePage(driver);
        OrderPage orderPage = new OrderPage(driver);

        homePage.open();
        homePage.acceptCookies();

        if (clickTopButton) {
            homePage.clickOrderButtonTop();
        } else {
            homePage.clickOrderButtonBottom();
        }

        orderPage.fillFirstOrderForm(name, surname, address, metroStation, phone);
        orderPage.fillSecondOrderForm(deliveryDate, rentPeriod, scooterColour, comment);
        orderPage.confirmOrder();

        assertTrue("Окно успешного оформления заказа не появилось", orderPage.isSuccessOrderMessageVisible());
    }

    private static String getDate(int days) {
        return LocalDate.now().plusDays(days).format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
    }
}
