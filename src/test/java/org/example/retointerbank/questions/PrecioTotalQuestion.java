package org.example.retointerbank.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.example.retointerbank.ui.ShopPage;
import org.example.retointerbank.interactions.ClickOnShadow;
import org.example.retointerbank.interactions.GetTextFromShadow;

/**
 * Question para obtener el precio total del carrito.
 * Navega al carrito haciendo clic en el icono y extrae el precio total.
 */
public class PrecioTotalQuestion implements Question<String> {

    public static PrecioTotalQuestion valor() {
        return new PrecioTotalQuestion();
    }

    @Override
    public String answeredBy(Actor actor) {
        // 1. Hacer clic en el icono del carrito (dentro de shop-app shadow)
        actor.attemptsTo(
                ClickOnShadow.element(
                        ShopPage.CART_ICON,
                        ShopPage.SHADOW_HOST_APP
                )
        );

        // 2. Esperar a que cargue la vista del carrito
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // 3. Obtener el texto del precio total (shop-app → shop-cart)
        String rawPrice = actor.asksFor(
                GetTextFromShadow.of(
                        ShopPage.CART_TOTAL_PRICE,
                        ShopPage.SHADOW_HOST_APP,
                        ShopPage.SHADOW_HOST_CART
                )
        );

        // 4. Retornar el precio formateado (mantener $ si lo tiene, limpiar espacios)
        String formatted = rawPrice.trim();

        // Si no tiene $, agregarlo
        if (!formatted.startsWith("$")) {
            formatted = "$" + formatted;
        }

        return formatted;
    }
}
