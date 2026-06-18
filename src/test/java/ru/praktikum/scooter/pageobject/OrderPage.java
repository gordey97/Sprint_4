package ru.praktikum.scooter.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Поле «Имя»
    private final By nameInput = By.xpath(".//input[@placeholder='* Имя']");

    // Поле «Фамилия»
    private final By surnameInput = By.xpath(".//input[@placeholder='* Фамилия']");

    // Поле «Адрес: куда привезти заказ»
    private final By addressInput = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");

    // Поле «Станция метро»
    private final By metroInput = By.xpath(".//input[@placeholder='* Станция метро']");

    // Поле «Телефон: на него позвонит курьер»
    private final By phoneInput = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");

    // Кнопка «Далее»
    private final By nextButton = By.xpath(".//button[text()='Далее']");

    // Поле «Когда привезти самокат»
    private final By deliveryDateInput = By.xpath(".//input[@placeholder='* Когда привезти самокат']");

    // Выпадающий список «Срок аренды»
    private final By rentPeriodDropdown = By.className("Dropdown-placeholder");

    // Поле «Комментарий для курьера»
    private final By commentInput = By.xpath(".//input[@placeholder='Комментарий для курьера']");

    // Кнопка «Заказать» в форме заказа
    private final By orderButton = By.xpath(".//div[contains(@class, 'Order_Buttons')]//button[text()='Заказать']");

    // Кнопка «Да» в модальном окне подтверждения
    private final By yesButton = By.xpath(".//button[text()='Да']");

    // Модальное окно с текстом об успешном оформлении заказа
    private final By successOrderMessage = By.xpath(".//div[contains(@class, 'Order_ModalHeader') and contains(text(), 'Заказ оформлен')]");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void fillFirstOrderForm(String name, String surname, String address, String metroStation, String phone) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput)).sendKeys(name);
        driver.findElement(surnameInput).sendKeys(surname);
        driver.findElement(addressInput).sendKeys(address);
        chooseMetroStation(metroStation);
        driver.findElement(phoneInput).sendKeys(phone);
        driver.findElement(nextButton).click();
    }

    public void fillSecondOrderForm(String deliveryDate, String rentPeriod, String scooterColour, String comment) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(deliveryDateInput)).sendKeys(deliveryDate, Keys.ENTER);
        chooseRentPeriod(rentPeriod);
        chooseScooterColour(scooterColour);
        driver.findElement(commentInput).sendKeys(comment);
    }

    public void confirmOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(orderButton)).click();
        wait.until(ExpectedConditions.elementToBeClickable(yesButton)).click();
    }

    public boolean isSuccessOrderMessageVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successOrderMessage)).isDisplayed();
    }

    private void chooseMetroStation(String metroStation) {
        driver.findElement(metroInput).click();
        driver.findElement(metroInput).sendKeys(metroStation);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(".//div[contains(@class, 'select-search__select')]//div[text()='" + metroStation + "']"))).click();
    }

    private void chooseRentPeriod(String rentPeriod) {
        driver.findElement(rentPeriodDropdown).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(".//div[@class='Dropdown-option' and text()='" + rentPeriod + "']"))).click();
    }

    private void chooseScooterColour(String scooterColour) {
        driver.findElement(By.id(scooterColour)).click();
    }
}
