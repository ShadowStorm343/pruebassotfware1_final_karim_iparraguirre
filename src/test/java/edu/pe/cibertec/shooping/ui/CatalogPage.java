package edu.pe.cibertec.shooping.ui;

import net.serenitybdd.screenplay.targets.Target;
import io.appium.java_client.AppiumBy;

public class CatalogPage {

    public static final Target SEARCH_FIELD = Target
            .the("search field")
            .located(AppiumBy.xpath("//android.widget.EditText[1]"));

    public static final Target PRODUCT_LIST = Target
            .the("product list")
            .located(AppiumBy.xpath("//androidx.recyclerview.widget.RecyclerView[1]"));

    public static Target categoryFilter(String category) {
        return Target
                .the(category + " category filter")
                .located(AppiumBy.xpath("//android.widget.TextView[@text='" + category + "']"));
    }

    public static Target productContaining(String keyword) {
        return Target
                .the("product containing " + keyword)
                .located(AppiumBy.xpath(
                        "//android.widget.TextView[contains(@text,'" + keyword + "')]"));
    }
}