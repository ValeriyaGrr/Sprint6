package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // === Локаторы для первой страницы заказа (личные данные) ===

    // Поле для ввода имени
    private final By nameField = By.xpath(".//input[@placeholder='* Имя']");

    // Поле для ввода фамилии
    private final By surnameField = By.xpath(".//input[@placeholder='* Фамилия']");

    // Поле для ввода адреса доставки
    private final By addressField = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");

    // Поле для выбора станции метро
    private final By metroStationField = By.xpath(".//input[@placeholder='* Станция метро']");

    // Поле для ввода номера телефона
    private final By phoneField = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");

    // Кнопка "Далее" для перехода ко второй странице заказа
    private final By nextButton = By.xpath(".//button[text()='Далее']");

    // === Локаторы для второй страницы заказа (про аренду) ===

    // Поле для выбора даты доставки
    private final By dateField = By.xpath(".//input[@placeholder='* Когда привезти самокат']");

    // Поле для выбора срока аренды
    private final By rentalPeriodField = By.xpath(".//div[text()='* Срок аренды']");

    // Опция "сутки" в выпадающем списке срока аренды
    private final By rentalPeriodOption = By.xpath(".//div[contains(@class, 'Dropdown-option') and text()='сутки']");

    // Чекбокс для выбора чёрного цвета самоката
    private final By scooterColorBlack = By.xpath(".//label[@for='black']");

    // Поле для комментария к заказу
    private final By commentField = By.xpath(".//input[@placeholder='Комментарий для курьера']");

    // Кнопка "Заказать" для подтверждения заказа
    private final By orderButton = By.xpath(".//div[contains(@class, 'Order_Buttons__1xGrp')]//button[text()='Заказать']");

    // Кнопка "Да" в модальном окне подтверждения заказа
    private final By yesButton = By.xpath(".//button[text()='Да']");

    // Модальное окно об успешном оформлении заказа
    private final By successModal = By.xpath(".//div[contains(@class, 'Order_Modal__YZ-d3')]");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // === Методы ===

    // Заполнение первой страницы заказа (личные данные)
    public void fillOrderForm(String name, String surname, String address, String metroStation, String phone) {
        driver.findElement(nameField).sendKeys(name);
        driver.findElement(surnameField).sendKeys(surname);
        driver.findElement(addressField).sendKeys(address);
        driver.findElement(metroStationField).sendKeys(metroStation);
        driver.findElement(phoneField).sendKeys(phone);
        driver.findElement(nextButton).click();
    }

    // Заполнение второй страницы заказа (дата, срок аренды, цвет, комментарий)
    public void fillRentForm(String date, String comment) {
        driver.findElement(dateField).sendKeys(date);
        driver.findElement(dateField).click();
        driver.findElement(rentalPeriodField).click();
        driver.findElement(rentalPeriodOption).click();
        driver.findElement(scooterColorBlack).click();
        driver.findElement(commentField).sendKeys(comment);
        driver.findElement(orderButton).click();
        driver.findElement(yesButton).click();
    }

    // Проверка, что модальное окно об успешном оформлении заказа отображается
    public boolean isSuccessModalDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successModal)).isDisplayed();
    }
}
