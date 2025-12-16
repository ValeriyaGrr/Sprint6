package ru.praktikum.qa.tests;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import ru.praktikum.qa.pages.MainPage;
import ru.praktikum.qa.pages.OrderPage;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OrderFirefoxTest extends BaseTest {

    static Stream<Arguments> orderData() {
        return Stream.of(
                Arguments.of("top", "Алина", "Козлова", "Москва, Рижский проезд 5", "", "+79654778988",
                        "23.12.2025", "четверо суток", "чёрный жемчуг", ""),
                Arguments.of("bottom", "Ольга", "Норина", "Москва, Арбат 1", "", "+79109446733",
                        "28.12.2025", "сутки", "серая безысходность", "Оставить у двери")
        );
    }

    @ParameterizedTest
    @MethodSource("orderData")
    void OrderInFirefox(String entryPoint, String firstName, String lastName, String address,
                                    String metro, String phone, String date, String period,
                                    String color, String comment) {
        MainPage mainPage = new MainPage(driver);
        OrderPage orderPage = new OrderPage(driver);

        mainPage.open();
        mainPage.acceptCookiesIfPresent();

        if ("top".equals(entryPoint)) {
            mainPage.clickOrderButtonTop();
        } else {
            mainPage.clickOrderButtonBottom();
        }

        orderPage.fillPersonalInfo(firstName, lastName, address, metro, phone);
        orderPage.fillOrderDetails(date, period, color, comment);
        orderPage.confirmOrder();

        String message = orderPage.getSuccessMessage();
        assertEquals("Заказ оформлен\nНомер заказа: .  Запишите его:\nпригодится, чтобы отслеживать статус",
                message.trim());
    }
}