package ru.praktikum.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Заголовок раздела «Вопросы о важном»
    private final By faqSectionTitle = By.xpath("//*[text()='Вопросы о важном']");

    // Кнопка «Заказать» в шапке сайта (верхняя)
    private final By orderButtonTop = By.xpath("//button[contains(@class, 'Button_Button') and text()='Заказать']");

    // Кнопка «Заказать» под описанием самоката (нижняя, крупная)
    private final By orderButtonBottom = By.xpath("//div[contains(@class, 'Home_FinishButton')]//button[text()='Заказать']");

    // Кнопка «да все привыкли» в баннере cookies (внизу страницы)
    private final By cookieAcceptButton = By.xpath("//button[text()='да все привыкли']");

    // Шаблон локатора для клика по заголовку вопроса (например, 'accordion__heading-0')
    private final String questionHeadingLocator = "//div[@id='accordion__heading-%d']";

    // Шаблон локатора для получения текста вопроса (внутри заголовка)
    private final String questionTextLocator = "//div[@id='accordion__heading-%d']//div[@class='accordion__button']";

    // Шаблон локатора для получения текста ответа под вопросом
    private final String answerTextLocator = "//div[@id='accordion__panel-%d']//p";

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        // Открываем главную страницу тренажёра (исправлен URL — убраны лишние пробелы)
        driver.get("https://qa-scooter.praktikum-services.ru/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(faqSectionTitle));
    }

    public void acceptCookiesIfPresent() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            WebElement button = shortWait.until(ExpectedConditions.elementToBeClickable(cookieAcceptButton));
            button.click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(cookieAcceptButton));
        } catch (Exception e) {
            // Если баннер cookies не появился — пропускаем (нормально)
        }
    }

    public void clickOrderButtonTop() {
        wait.until(ExpectedConditions.elementToBeClickable(orderButtonTop)).click();
    }

    public void clickOrderButtonBottom() {
        WebElement button = driver.findElement(orderButtonBottom);
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block: 'center'});", button);
        wait.until(ExpectedConditions.elementToBeClickable(orderButtonBottom)).click();
    }

    public String getQuestionText(int index) {
        By locator = By.xpath(String.format(questionTextLocator, index));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }

    public void clickQuestion(int index) {
        By locator = By.xpath(String.format(questionHeadingLocator, index));
        WebElement question = wait.until(ExpectedConditions.elementToBeClickable(locator));
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block: 'center', behavior: 'smooth'});", question);
        try {
            Thread.sleep(200);
        } catch (InterruptedException ignored) {
        }
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", question);
    }

    public String getAnswerText(int index) {
        By locator = By.xpath(String.format(answerTextLocator, index));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return driver.findElement(locator).getText().trim();
    }
}