package edu.pe.cibertec.shooping.steps;

import edu.pe.cibertec.shooping.hooks.AppiumHooks;
import edu.pe.cibertec.shooping.tasks.FilterByCategory;
import edu.pe.cibertec.shooping.tasks.Login;
import edu.pe.cibertec.shooping.ui.CatalogPage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.questions.Visibility;
import org.junit.jupiter.api.Assertions;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class CatalogSteps {

    private String keyword;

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

    @Given("que el usuario esta en el catalogo")
    public void usuarioEnCatalogo() {
        OnStage.theActorCalled("Andrea")
                .attemptsTo(Login.withCredentials("admin@test.com", "123456"));
    }

    @When("navega al catalogo de productos")
    public void navegaAlCatalogo() {
        // la pantalla de productos carga automáticamente tras el login
    }

    @When("busca el producto {string}")
    public void buscaProducto(String productName) {
        this.keyword = productName;
        OnStage.theActorInTheSpotlight()
                .attemptsTo(Enter.theValue(productName).into(CatalogPage.SEARCH_FIELD));
    }

    @When("filtra por la categoria {string}")
    public void filtraPorCategoria(String category) {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(FilterByCategory.of(category));
    }

    @Then("deberia ver la lista de productos disponibles")
    public void verificaListaProductos() {
        OnStage.theActorInTheSpotlight()
                .should(seeThat(Visibility.of(CatalogPage.PRODUCT_LIST).asBoolean(),
                        equalTo(true)));
    }

    @Then("deberia ver productos que contengan {string}")
    public void verificaProductosQueContengan(String keyword) {
        OnStage.theActorInTheSpotlight()
                .should(seeThat(Visibility.of(CatalogPage.productContaining(keyword)).asBoolean(),
                        equalTo(true)));
    }

    @Then("deberia ver productos de la categoria {string}")
    public void verificaProductosDeCategoria(String category) {
        OnStage.theActorInTheSpotlight()
                .should(seeThat(Visibility.of(CatalogPage.categoryFilter(category)).asBoolean(),
                        equalTo(true)));
    }
}