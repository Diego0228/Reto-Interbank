package org.example.retointerbank.ui;

import net.serenitybdd.screenplay.targets.Target;

public class ShopPage {
    public static final Target CHAQUETA_HOMBRE = Target.the("Categoría chaquetas hombre")
        .locatedBy("//a[@href='/list/mens_outerwear']");
    public static final Target CHAQUETA_MUJER = Target.the("Categoría chaquetas mujer")
        .locatedBy("//a[@href='/list/ladies_outerwear']");
    public static final Target TALLA = Target.the("Talla de chaqueta")
        .locatedBy("//select[@name='size']");
    public static final Target AGREGAR_CARRITO = Target.the("Botón agregar al carrito")
        .locatedBy("//button[contains(text(),'Add to Cart')]");
    public static final Target PRECIO_TOTAL = Target.the("Precio total")
        .locatedBy("//div[@id='total']");
    public static final Target CHECKOUT = Target.the("Botón Checkout")
        .locatedBy("//button[contains(text(),'Checkout')]");

    // Mensaje de confirmación después del checkout
    public static final Target MENSAJE_CONFIRMACION = Target.the("Mensaje de confirmación")
        .locatedBy("//h1[contains(text(),'Thank you')] | //div[contains(@class,'confirmation')] | //p[contains(text(),'order')]");

    // ============ SELECTORES PARA SHADOW DOM ============
    // Host raíz
    public static final String SHADOW_HOST_APP = "shop-app";

    // Categorías (dentro de shop-app shadow)
    public static final String CATEGORIA_HOMBRE_SHADOW = "a[href='/list/mens_outerwear']";
    public static final String CATEGORIA_MUJER_SHADOW = "a[href='/list/ladies_outerwear']";

    // Lista de productos (dentro de shop-list shadow)
    public static final String SHADOW_HOST_LIST = "shop-list";

    // Primer item de la lista
    public static final String SHADOW_FIRST_LIST_ITEM = "ul.grid li:first-of-type a";

    // Alternativamente, ruta completa a la primera imagen:
    // shop-app → shop-list → ul.grid → li:first → a → shop-list-item → shop-image → img#img
    public static final String SHADOW_HOST_LIST_ITEM = "shop-list-item";
    public static final String SHADOW_HOST_IMAGE = "shop-image";
    public static final String SHADOW_IMG_SELECTOR = "img#img";

    // Shadow DOM detail view hosts y select de talla
    public static final String SHADOW_HOST_DETAIL = "shop-detail"; // dentro de shop-app cuando page=detail
    public static final String SHADOW_HOST_SIZE_WRAPPER = "shop-select"; // envoltorio del select
    public static final String SHADOW_SIZE_SELECT = "select#sizeSelect"; // selector final de talla
    public static final String ADD_TO_CART_BUTTON = "button[aria-label='Add this item to cart']"; // botón agregar al carrito

    // Modal del carrito (aparece después de agregar al carrito)
    public static final String SHADOW_CART_MODAL = "shop-cart-modal";
    public static final String CART_MODAL_CLOSE_BTN = "#closeBtn"; // botón cerrar dentro del modal
    public static final String CART_MODAL_CHECKOUT_BTN = "a[href='/checkout']"; // botón checkout dentro del modal

    // Icono del carrito en header (para ver el carrito)
    public static final String CART_ICON = "a[href='/cart']"; // link al carrito dentro de shop-app

    // Vista del carrito (shop-cart dentro de shop-app cuando page=cart)
    public static final String SHADOW_HOST_CART = "shop-cart";
    public static final String CART_TOTAL_PRICE = "span.subtotal"; // selector del precio total en el carrito

    // Vista de checkout (shop-checkout dentro de shop-app cuando page=checkout)
    public static final String SHADOW_HOST_CHECKOUT = "shop-checkout";

    // Campos del formulario de checkout (dentro de shop-checkout shadow)
    public static final String CHECKOUT_EMAIL = "input#accountEmail";
    public static final String CHECKOUT_PHONE = "input#accountPhone";
    public static final String CHECKOUT_ADDRESS = "input#shipAddress";
    public static final String CHECKOUT_CITY = "input#shipCity";
    public static final String CHECKOUT_STATE = "input#shipState";
    public static final String CHECKOUT_ZIP = "input#shipZip";
    public static final String CHECKOUT_CARDHOLDER_NAME = "input#ccName";
    public static final String CHECKOUT_CARD_NUMBER = "input#ccNumber";
    public static final String CHECKOUT_CVV = "input#ccCVV";
    public static final String CHECKOUT_PLACE_ORDER_BTN = "input[value='Place Order']";

    // Mensaje de confirmación después del checkout exitoso
    public static final String CHECKOUT_SUCCESS_MESSAGE = "h1"; // "Thank you" dentro de shop-checkout
    public static final String CHECKOUT_SUCCESS_HEADER = "header[state='success']";
    public static final String CHECKOUT_SUCCESS_TITLE = "header[state='success'] h1";
    public static final String CHECKOUT_SUCCESS_PARAGRAPH = "header[state='success'] p";
}
