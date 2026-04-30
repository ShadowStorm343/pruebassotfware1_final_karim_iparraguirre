package edu.pe.cibertec.shooping.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class ShippingPage {

    public static final Target ADDRESS_FIELD = Target
            .the("address field")
            .located(AppiumBy.xpath("//android.widget.EditText[1]"));

    public static final Target CITY_FIELD = Target
            .the("city field")
            .located(AppiumBy.xpath("//android.widget.EditText[2]"));

    public static final Target SAVE_ADDRESS_BUTTON = Target
            .the("save address button")
            .located(AppiumBy.xpath("//android.widget.Button[@text='Guardar']"));
}