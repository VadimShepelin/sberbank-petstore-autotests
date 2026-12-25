package io.github.vadimshepelin.ui.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.github.vadimshepelin.config.Config;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.Wait;
import static com.codeborne.selenide.WebDriverRunner.url;

/**
 * Главная страница СберБанка.
 */
public class MainPage {

    private final SelenideElement sberOnlineButton =
            $("button[aria-label='Перейти в СберБанк Онлайн']").as("Кнопка «СберБанк Онлайн»");

    public void open() {
        Selenide.open(Config.MAIN_PAGE_URL);
    }

    public void goToSberOnline() {
        // кнопка начинает работать не сразу, поэтому нажимаем до перехода
        Wait().until(driver -> {
            sberOnlineButton.click();
            return url().startsWith(Config.LOGIN_PAGE_URL);
        });
    }
}
