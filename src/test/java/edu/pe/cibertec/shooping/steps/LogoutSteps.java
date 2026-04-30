package edu.pe.cibertec.shooping.steps;

import edu.pe.cibertec.shooping.tasks.Login;
import edu.pe.cibertec.shooping.ui.LoginScreen;
import edu.pe.cibertec.shooping.ui.ProfilePage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.questions.Visibility;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class LogoutSteps {

    @Before
    public void setUp() {
        // el driver ya está inicializado en AppiumHooks
    }

    @After
    public void tearDown() {
        // el driver se cierra en AppiumHooks
    }

    @Given("que el usuario esta logueado en la aplicacion")
    public void usuarioLogueado() {
        OnStage.theActorCalled("Andrea")
                .attemptsTo(Login.withCredentials("admin@test.com", "123456"));
    }

    @When("hace clic en el menu de usuario")
    public void haceCilcEnMenuUsuario() {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(Click.on(ProfilePage.USER_MENU));
    }

    @And("hace clic en cerrar sesion")
    public void haceClicEnCerrarSesion() {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(Click.on(ProfilePage.LOGOUT_BUTTON));
    }

    @Then("deberia regresar a la pantalla de login")
    public void verificaRegresoPantallaLogin() {
        OnStage.theActorInTheSpotlight()
                .should(seeThat(Visibility.of(LoginScreen.EMAIL_FIELD).asBoolean(),
                        equalTo(true)));
    }
}