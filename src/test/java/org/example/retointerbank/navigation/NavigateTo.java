package org.example.retointerbank.navigation;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;
import org.example.retointerbank.ui.ShopHomePage;

/**
 * Facade para tareas de navegación usando Screenplay Pattern.
 * Proporciona una API fluida y descriptiva para navegar a diferentes páginas.
 *
 * Principios aplicados:
 * - Single Responsibility: Solo se encarga de crear tareas de navegación
 * - Open/Closed: Extendible para nuevas páginas sin modificar el código existente
 * - Interface Segregation: Métodos específicos por página en lugar de uno genérico
 *
 * Ejemplo de uso:
 * <pre>
 *   actor.attemptsTo(NavigateTo.theShopHomePage());
 * </pre>
 *
 * @author Reto Interbank Team
 * @version 1.0
 */
public class NavigateTo {

    private NavigateTo() {
        // Constructor privado para prevenir instanciación (Utility class pattern)
    }

    /**
     * Navega a la página principal de la tienda SHOP.
     * Utiliza la URL definida en {@link ShopHomePage} mediante @DefaultUrl.
     *
     * @return Performable que abre la página principal de SHOP
     */
    public static Performable theShopHomePage() {
        return Task.where("{0} navega a la página principal de SHOP",
                Open.browserOn().the(ShopHomePage.class));
    }

}

