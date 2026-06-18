package ru.praktikum.scooter.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public static final String PAGE_URL = "https://qa-scooter.praktikum-services.ru/";

    // Кнопка принятия cookies
    private final By cookiesButton = By.id("rcc-confirm-button");

    // Кнопка «Заказать» в шапке страницы
    private final By orderButtonTop = By.xpath(".//div[contains(@class, 'Header_Nav')]//button[text()='Заказать']");

    // Кнопка «Заказать» внизу страницы
    private final By orderButtonBottom = By.xpath(".//div[contains(@class, 'Home_FinishButton')]//button[text()='Заказать']");

    // Блок «Вопросы о важном»
    private final By importantQuestionsBlock = By.className("Home_FAQ__3uVm4");

    // Вопрос из выпадающего списка
    private By questionByNumber(int questionNumber) {
        return By.id("accordion__heading-" + questionNumber);
    }

    // Ответ из выпадающего списка
    private By answerByNumber(int questionNumber) {
        return By.id("accordion__panel-" + questionNumber);
    }

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(PAGE_URL);
    }

    public void acceptCookies() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(cookiesButton)).click();
        } catch (Exception ignored) {
        }
    }

    public void clickOrderButtonTop() {
        wait.until(ExpectedConditions.elementToBeClickable(orderButtonTop)).click();
    }

    public void clickOrderButtonBottom() {
        WebElement button = wait.until(ExpectedConditions.presenceOfElementLocated(orderButtonBottom));
        scrollToElement(button);
        wait.until(ExpectedConditions.elementToBeClickable(orderButtonBottom)).click();
    }

    public String openQuestionAndGetAnswer(int questionNumber) {
        WebElement questionsBlock = wait.until(ExpectedConditions.presenceOfElementLocated(importantQuestionsBlock));
        scrollToElement(questionsBlock);

        wait.until(ExpectedConditions.elementToBeClickable(questionByNumber(questionNumber))).click();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(answerByNumber(questionNumber))).getText();
    }

    private void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
    }
}
