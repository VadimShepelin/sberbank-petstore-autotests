package io.github.vadimshepelin.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Настройки проекта из файла config.properties.
 */
public final class Config {

    private static final Properties PROPERTIES = load();

    public static final String MAIN_PAGE_URL = PROPERTIES.getProperty("ui.main.page.url");
    public static final String LOGIN_PAGE_URL = PROPERTIES.getProperty("ui.login.page.url");
    public static final String BROWSER_ARGS = PROPERTIES.getProperty("ui.browser.args");
    public static final String API_URL = PROPERTIES.getProperty("api.url");

    private Config() {
    }

    private static Properties load() {
        Properties properties = new Properties();
        try (InputStream file = Config.class.getResourceAsStream("/config.properties")) {
            properties.load(file);
        } catch (IOException e) {
            throw new IllegalStateException("Не удалось прочитать config.properties", e);
        }
        return properties;
    }
}
