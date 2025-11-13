package org.example.retointerbank.ui.base;

import com.typesafe.config.Config;
import com.typesafe.config.ConfigFactory;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Clase base para todos los PageObjects del proyecto.
 * Proporciona funcionalidades comunes y reutilizables para la interacción con páginas web.
 *
 * Principios SOLID aplicados:
 * - Single Responsibility: Encapsula solo comportamientos comunes de páginas
 * - Open/Closed: Las páginas hijas extienden sin modificar esta clase
 * - Liskov Substitution: Cualquier PageObject puede ser sustituido por esta clase base
 * - Dependency Inversion: Depende de abstracciones (PageObject de Serenity)
 *
 * @author Reto Interbank Team
 * @version 1.0
 */
public abstract class BasePage extends PageObject {

    protected static final int LONG_TIMEOUT_SECONDS = 30;

    private final Config config;

    /**
     * Constructor que inicializa la configuración de la página.
     */
    protected BasePage() {
        this.config = ConfigFactory.load();
    }

    /**
     * Obtiene la URL base configurada en serenity.conf.
     *
     * @return URL base de la aplicación
     */
    protected String getBaseUrl() {
        return config.hasPath("webdriver.base.url")
                ? config.getString("webdriver.base.url")
                : "";
    }

    /**
     * Espera hasta que la página esté completamente cargada.
     */
    protected void waitForPageToLoad() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(LONG_TIMEOUT_SECONDS));
        wait.until(driver -> {
            Object result = ((JavascriptExecutor) driver).executeScript("return document.readyState");
            return result != null && result.equals("complete");
        });
    }

    /**
     * Obtiene la URL actual de la página.
     *
     * @return URL actual
     */
    protected String getCurrentUrl() {
        return getDriver().getCurrentUrl();
    }
}

