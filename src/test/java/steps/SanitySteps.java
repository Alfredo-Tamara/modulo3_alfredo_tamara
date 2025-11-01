package steps;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;

import org.testng.Assert;

public class SanitySteps {

    @Given("que abro la home de Juice Shop")
    public void abroHome() {
        Hooks.driver.get("https://juice-shop.herokuapp.com/");
        try { new pages.Banners(Hooks.driver).dismissAll(); } catch (Exception ignored) {}
    }

    @Then("el título debería contener {string}")
    public void validarTitulo(String texto) {
        Assert.assertTrue(Hooks.driver.getTitle().contains(texto),
                "El título no contiene: " + texto + " -> " + Hooks.driver.getTitle());
    }
}
