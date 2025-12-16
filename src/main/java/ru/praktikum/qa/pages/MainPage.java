package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Локатор для верхней кнопки "Заказать"
    private final By orderButtonTop = By.xpath("//button[contains(@class, 'Button_Button') and text()='Заказать']");

    // Локатор для нижней кнопки "Заказать"
    private final By orderButtonBottom = By.xpath("//div[contains(@class, 'Home_FinishButton')]//button[text()='Заказать']");

    // Локатор для заголовка раздела "Вопросы о важном"
    private final By faqSection = By.xpath("//*[text()='Вопросы о важном']");

    // Локатор для заголовка вопроса в FAQ (используется с индексом)
    private final String questionHeaderLocator = "//div[@id='accordion__heading-%d']//div[@class='accordion__button']";

    // Локатор для ответа на вопрос в FAQ (используется с индексом)
    private final String questionAnswerLocator = "//div[@id='accordion__panel-%d']//p";

    // Локатор для клика по вопросу в FAQ (используется с индексом)
    private final String questionClickLocator = "//div[@id='accordion__heading-%d']";

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Открытие главной страницы и ожидание загрузки раздела "Вопросы о важном"
    public void open() {
        driver.get("https://qa-scooter.praktikum-services.ru/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(faqSection));
    }

    // Клик по верхней кнопке "Заказать"
    public void clickOrderButtonTop() {
        wait.until(ExpectedConditions.elementToBeClickable(orderButtonTop)).click();
    }

    // Клик по нижней кнопке "Заказать" (с предварительной прокруткой)
    public void clickOrderButtonBottom() {
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", driver.findElement(orderButtonBottom));
        wait.until(ExpectedConditions.elementToBeClickable(orderButtonBottom)).click();
    }

    // Получение текста вопроса по индексу (0–7)
    public String getQuestionText(int index) {
        By locator = By.xpath(String.format(questionHeaderLocator, index));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }

    // Клик по вопросу по индексу (0–7)
    public void clickQuestion(int index) {
        By locator = By.xpath(String.format(questionClickLocator, index));
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    // Получение текста ответа по индексу (0–7)
    public String getAnswerText(int index) {
        By locator = By.xpath(String.format(questionAnswerLocator, index));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return driver.findElement(locator).getText();
    }

    // Проверка, отображается ли ответ на вопрос в FAQ по индексу (0–7)
    public boolean isFAQAnswerDisplayed(int index) {
        By locator = By.xpath(String.format(questionAnswerLocator, index));
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
