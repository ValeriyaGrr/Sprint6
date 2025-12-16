package ru.praktikum.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // === Страница 1: Ввод личных данных ===

    // Поле «Имя» (обязательное)
    private final By nameInput = By.xpath(".//input[@placeholder='* Имя']");

    // Поле «Фамилия» (обязательное)
    private final By surnameInput = By.xpath(".//input[@placeholder='* Фамилия']");

    // Поле «Адрес: куда привезти заказ» (обязательное)
    private final By addressInput = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");

    // Поле «Станция метро» (открывает выпадающий список)
    private final By metroInput = By.xpath(".//input[@placeholder='* Станция метро']");

    // Поле «Телефон: на него позвонит курьер» (обязательное)
    private final By phoneInput = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");

    // Кнопка «Далее» (переход на страницу деталей аренды)
    private final By nextButton = By.xpath(".//button[text()='Далее']");

    // === Страница 2: Про аренду ===

    // Поле «Когда привезти самокат» (открывает календарь)
    private final By deliveryDateInput = By.xpath(".//input[@placeholder='* Когда привезти самокат']");

    // Триггер выпадающего списка «Срок аренды»
    private final By rentalPeriodTrigger = By.xpath(".//div[text()='* Срок аренды']");

    // Опция «чёрный» (чекбокс + надпись)
    private final By scooterColorBlack = By.xpath(".//label[@for='black']");

    // Опция «серый» (чекбокс + надпись)
    private final By scooterColorGrey = By.xpath(".//label[@for='grey']");

    // Поле «Комментарий для курьера» (необязательное)
    private final By commentInput = By.xpath(".//input[@placeholder='Комментарий для курьера']");

    // Кнопка «Заказать» (на странице деталей)
    private final By submitOrderButton = By.xpath(".//div[contains(@class, 'Order_Buttons__1xGrp')]//button[text()='Заказать']");

    // === Модальные окна ===

    // Кнопка «Да» в модальном окне подтверждения «Хотите оформить заказ?»
    private final By confirmOrderYesButton = By.xpath(".//button[text()='Да']");

    // Заголовок модального окна об успешном оформлении заказа
    private final By successModalHeader = By.xpath("//div[contains(@class, 'Order_Modal')]//div[contains(text(), 'Заказ оформлен')]");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void fillPersonalInfo(String firstName, String lastName, String address, String metro, String phone) {
        driver.findElement(nameInput).sendKeys(firstName);
        driver.findElement(surnameInput).sendKeys(lastName);
        driver.findElement(addressInput).sendKeys(address);

        driver.findElement(metroInput).click();
        By metroOption = By.xpath("//div[contains(@class, 'select-search__select') and contains(text(), '" + metro + "')]");
        wait.until(ExpectedConditions.elementToBeClickable(metroOption)).click();

        driver.findElement(phoneInput).sendKeys(phone);
        driver.findElement(nextButton).click();
    }

    public void fillOrderDetails(String date, String period, String color, String comment) {

        driver.findElement(rentalPeriodTrigger).click();
        By periodOption = By.xpath("//div[contains(@class, 'Dropdown-option') and text()='" + period + "']");
        wait.until(ExpectedConditions.elementToBeClickable(periodOption)).click();


        WebElement dateField = driver.findElement(deliveryDateInput);
        dateField.sendKeys(date);
        dateField.sendKeys(org.openqa.selenium.Keys.TAB); // или dateField.click(); dateField.sendKeys(Keys.ESCAPE);

        if (color.toLowerCase().contains("чёрн")) {
            driver.findElement(scooterColorBlack).click();
        } else if (color.toLowerCase().contains("сер")) {
            driver.findElement(scooterColorGrey).click();
        }

        if (!comment.isEmpty()) {
            driver.findElement(commentInput).sendKeys(comment);
        }

        driver.findElement(submitOrderButton).click();
    }
    public void confirmOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmOrderYesButton)).click();
    }

    public String getSuccessMessage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(successModalHeader));
        return driver.findElement(successModalHeader).getText().trim();
    }
}
