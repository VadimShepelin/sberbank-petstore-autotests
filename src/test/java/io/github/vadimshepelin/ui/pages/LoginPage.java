package io.github.vadimshepelin.ui.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;

/**
 * Страница входа в СберБанк Онлайн.
 */
public class LoginPage {

    private final SelenideElement loginAndPasswordButton =
            $("button[aria-label='По логину и паролю']").as("Кнопка «По логину и паролю»");
    private final SelenideElement loginInput = $("input[name='login']").as("Поле «Логин»");
    private final SelenideElement passwordInput = $("input[name='password']").as("Поле «Пароль»");
    private final SelenideElement submitButton = $("button[data-testid='button-continue']").as("Кнопка «Войти»");
    private final SelenideElement errorMessage = $("#password-error").as("Сообщение об ошибке");

    public void chooseLoginAndPassword() {
        loginAndPasswordButton.click();
    }

    public void fillForm(String login, String password) {
        loginInput.setValue(login);
        passwordInput.setValue(password);
    }

    public void submit() {
        submitButton.click();
    }

    public void shouldHaveError(String message) {
        errorMessage.shouldHave(text(message));
    }
}
