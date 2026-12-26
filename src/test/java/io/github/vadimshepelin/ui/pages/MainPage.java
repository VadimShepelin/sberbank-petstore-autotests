package io.github.vadimshepelin.ui.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.github.vadimshepelin.config.Config;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.Wait;
import static com.codeborne.selenide.WebDriverRunner.url;

public class MainPage {

    private final SelenideElement sberOnlineButton =
            $("button.header-widget-sbol-button__main").as("Кнопка «СберБанк Онлайн»");

    public void open() {
        Selenide.open(Config.MAIN_PAGE_URL);
    }

    public void goToSberOnline() {
        sberOnlineButton.shouldBe(visible);

        // Кнопка видна раньше, чем скрипты сайта вешают на неё обработчик: первый клик может пропасть
        Wait().until(driver -> {
            if (sberOnlineButton.is(visible)) {
                sberOnlineButton.click();
            }
            return url().startsWith(Config.LOGIN_PAGE_URL);
        });
    }
}
