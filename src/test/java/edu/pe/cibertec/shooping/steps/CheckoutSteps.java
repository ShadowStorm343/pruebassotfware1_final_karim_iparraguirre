package edu.pe.cibertec.shooping.steps;

import edu.pe.cibertec.shooping.tasks.FilterByCategory;
import edu.pe.cibertec.shooping.tasks.Login;
import edu.pe.cibertec.shooping.ui.CheckoutPage;
import edu.pe.cibertec.shooping.ui.ShippingPage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.questions.Visibility;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class CheckoutSteps {

    @Before
    public void setUp() {
        // el driver ya está inicializado en AppiumHooks
    }

    @After
    public void tearDown() {
        // el driver se cierra en AppiumHooks
    }

    @Given("que el usuario tiene productos en el carrito")
    public void usuarioConProductosEnCarrito() {
        OnStage.theActorCalled("Andrea")
                .attemptsTo(Login.withCredentials("admin@test.com", "123456"));
    }

    @Given("que el usuario tiene el carrito vacio")
    public void usuarioConCarritoVacio() {
        OnStage.theActorCalled("Andrea")
                .attemptsTo(Login.withCredentials("user1@test.com", "password1"));
    }

    @When("procede al checkout")
    public void procedeAlCheckout() {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(Click.on(CheckoutPage.CHECKOUT_BUTTON));
    }

    @When("intenta proceder al checkout")
    public void intentaProcedeAlCheckout() {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(Click.on(CheckoutPage.CHECKOUT_BUTTON));
    }

    @And("ingresa los datos de envio")
    public void ingresaDatosDeEnvio() {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(
                        Enter.theValue("Av. Lima 123").into(ShippingPage.ADDRESS_FIELD),
                        Enter.theValue("Lima").into(ShippingPage.CITY_FIELD),
                        Click.on(ShippingPage.SAVE_ADDRESS_BUTTON)
                );
    }

    @And("no ingresa los datos de envio")
    public void noIngresaDatosDeEnvio() {
        // el usuario deja los campos de envio vacios
    }

    @And("confirma la compra")
    public void confirmaLaCompra() {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(Click.on(CheckoutPage.CONFIRM_BUTTON));
    }

    @Then("deberia ver el mensaje de compra exitosa")
    public void verificaMensajeCompraExitosa() {
        OnStage.theActorInTheSpotlight()
                .should(seeThat(Visibility.of(CheckoutPage.SUCCESS_MESSAGE).asBoolean(),
                        equalTo(true)));
    }

    @Then("deberia ver mensaje de carrito vacio")
    public void verificaMensajeCarritoVacio() {
        OnStage.theActorInTheSpotlight()
                .should(seeThat(Visibility.of(CheckoutPage.EMPTY_CART_MESSAGE).asBoolean(),
                        equalTo(true)));
    }

    @Then("deberia ver un mensaje de error de direccion requerida")
    public void verificaMensajeErrorDireccion() {
        OnStage.theActorInTheSpotlight()
                .should(seeThat(Visibility.of(CheckoutPage.ADDRESS_ERROR_MESSAGE).asBoolean(),
                        equalTo(true)));
    }
}