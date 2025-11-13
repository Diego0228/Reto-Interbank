package org.example.retointerbank.steps;

import io.cucumber.java.Before;
import io.cucumber.java.ParameterType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

/**
 * Definiciones de parámetros personalizados para Cucumber con Screenplay.
 * Permite usar actores con nombres y géneros desde los features.
 *
 * Ejemplos de uso en features:
 * <pre>
 *   Dado que Juan abre la tienda SHOP
 *   Cuando él agrega una chaqueta
 *   Entonces él verifica el precio
 *
 *   Dado que María abre la tienda SHOP
 *   Cuando ella agrega una chaqueta
 *   Entonces ella verifica el precio
 *
 *   Dado que los usuarios abren la tienda SHOP
 *   Cuando ellos agregan chaquetas
 * </pre>
 *
 * @author Reto Interbank Team
 * @version 2.0
 */
public class ParameterDefinitions {

    /**
     * Inicializa el escenario (stage) antes de cada escenario.
     * Se ejecuta una vez por escenario de Cucumber.
     */
    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    /**
     * Parameter type unificado para capturar:
     * - Nombres propios (inician con mayúscula, incluyendo acentos)
     * - Formas genéricas: el usuario | la usuaria | los usuarios | las usuarias
     * - Pronombres: él | ella | ellos | ellas
     *
     * Si el token es un nombre, crea (o recupera) el actor con ese nombre.
     * Si es un pronombre / forma genérica que ya fue definida como nombre antes, retorna el actor en spotlight.
     *
     * Reglas:
     * 1. El primer uso DEBE ser con un nombre (p.ej. "Juan") antes de usar "él".
     * 2. Si se usa un pronombre sin actor previo se lanza IllegalStateException para guiar al redactor.
     *
     * Regex explicado:
     * (?:[A-ZÁÉÍÓÚÑ][\wÁÉÍÓÚÑáéíóúñ]+) -> Nombre propio iniciado en mayúscula
     * |él|ella|ellos|ellas -> Pronombres
     * |el usuario|la usuaria|los usuarios|las usuarias -> Formas genéricas
     */
    @ParameterType("(?:[A-ZÁÉÍÓÚÑ][\\wÁÉÍÓÚÑáéíóúñ]+|él|ella|ellos|ellas|el usuario|la usuaria|los usuarios|las usuarias)")
    public Actor actor(String token) {
        String lowered = token.toLowerCase();
        boolean esPronombre = lowered.matches("él|ella|ellos|ellas");
        boolean esGenerico = lowered.matches("el usuario|la usuaria|los usuarios|las usuarias");
        if (esPronombre || esGenerico) {
            Actor spotlight = OnStage.theActorInTheSpotlight();
            if (spotlight == null) {
                throw new IllegalStateException("Se usó '" + token + "' antes de definir un actor por nombre. Define primero: 'Dado que Juan abre la tienda'.");
            }
            return spotlight;
        }
        return OnStage.theActorCalled(token);
    }

}
