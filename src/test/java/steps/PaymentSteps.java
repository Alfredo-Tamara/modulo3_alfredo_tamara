// src/test/java/steps/PaymentSteps.java
package steps;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;

import org.testng.Assert;
import pages.PaymentPage;

public class PaymentSteps {

    @When("agrego una tarjeta de pruebas válida")
    public void agregoTarjetaPruebas() {
        new PaymentPage(Hooks.driver).addCard("4917484589897107", "01", "2026", "Test User");
    }

    @Then("debo ver la tarjeta guardada")
    public void tarjetaGuardada() {
        Assert.assertTrue(new PaymentPage(Hooks.driver).isAnyCardVisible(), "No se ve la tarjeta guardada");
    }
}

