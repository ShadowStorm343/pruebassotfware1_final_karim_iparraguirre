package edu.pe.cibertec.shooping.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class ProfilePage {

    public static final Target USER_MENU = Target
            .the("user menu button")
            .located(AppiumBy.xpath("//android.widget.ImageButton[@content-desc='More options']"));

    public static final Target LOGOUT_BUTTON = Target
            .the("logout button")
            .located(AppiumBy.xpath("//android.widget.TextView[@text='Cerrar sesion']"));

    public static final Target USER_EMAIL = Target
            .the("user email label")
            .located(AppiumBy.xpath("//android.widget.TextView[@text='admin@test.com']"));
}