package io.github.vadimshepelin.ui.steps;

import io.cucumber.java.ru.Дано;
import io.cucumber.java.ru.И;
import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;
import io.github.vadimshepelin.factory.TestDataFactory;
import io.github.vadimshepelin.ui.pages.LoginPage;
import io.github.vadimshepelin.ui.pages.MainPage;

/**
 * Шаги Cucumber: связывают строки сценария login.feature с методами страниц.
 */
public class LoginSteps {

    private final MainPage mainPage = new MainPage();
    private final LoginPage loginPage = new LoginPage();

    @Дано("открыта главная страница СберБанка")
    public void openMainPage() {
        mainPage.open();
    }

    @Когда("пользователь переходит в СберБанк Онлайн")
    public void goToSberOnline() {
        mainPage.goToSberOnline();
    }

    @И("выбирает вход по логину и паролю")
    public void chooseLoginAndPassword() {
        loginPage.chooseLoginAndPassword();
    }

    @И("вводит произвольные логин и пароль")
    public void fillForm() {
        loginPage.fillForm(TestDataFactory.randomString(), TestDataFactory.randomString());
    }

    @И("нажимает кнопку \"Войти\"")
    public void submit() {
        loginPage.submit();
    }

    @Тогда("появляется ошибка {string}")
    public void checkError(String message) {
        loginPage.shouldHaveError(message);
    }
}
