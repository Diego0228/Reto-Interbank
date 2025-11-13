package org.example.retointerbank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import org.example.retointerbank.navigation.NavigateTo;

/**
 * Task de alto nivel para abrir la tienda SHOP.
 * Encapsula el flujo completo de navegación a la página principal.
 *
 * Diferencia con NavigateTo:
 * - NavigateTo: Utilitario genérico de navegación (bajo nivel)
 * - Este Task: Flujo de negocio específico (alto nivel)
 *
 * Ejemplo de uso:
 * <pre>
 *   actor.attemptsTo(AbrirLaTiendaTask.enLaPaginaPrincipal());
 * </pre>
 *
 * @author Reto Interbank Team
 * @version 2.0
 */
public class AbrirLaTiendaTask {

    private AbrirLaTiendaTask() {
        // Constructor privado (Utility class pattern)
    }

    /**
     * Abre la tienda SHOP navegando a la página principal
     * y validando que la página cargó correctamente.
     *
     * Este es un Task de alto nivel que compone:
     * 1. Navegación a la home page
     * 2. Espera de carga completa
     *
     * @return Performable que ejecuta el flujo completo
     */
    public static Performable abrirLaTienda() {
        return Task.where("{0} abre la tienda SHOP",
                NavigateTo.theShopHomePage()
        );
    }

}
