package edu.pe.cibertec.shooping.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class CheckoutPage {

    public static final Target CHECKOUT_BUTTON = Target
            .the("checkout button")
            .located(AppiumBy.xpath("//android.widget.Button[@text='Checkout']"));

    public static final Target CONFIRM_BUTTON = Target
            .the("confirm button")
            .located(AppiumBy.xpath("//android.widget.Button[@text='Confirmar']"));

    public static final Target SUCCESS_MESSAGE = Target
            .the("success message")
            .located(AppiumBy.xpath("//android.widget.TextView[@text='Compra exitosa']"));

    public static final Target EMPTY_CART_MESSAGE = Target
            .the("empty cart message")
            .located(AppiumBy.xpath("//android.widget.TextView[@text='Carrito vacio']"));

    public static final Target ADDRESS_ERROR_MESSAGE = Target
            .the("address error message")
            .located(AppiumBy.xpath(
                    "//android.widget.TextView[@text='Direccion de envio requerida']"));
}