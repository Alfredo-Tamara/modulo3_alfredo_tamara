// src/test/java/steps/OrdersSteps.java
package steps;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;

import org.testng.Assert;
import pages.OrdersPage;

public class OrdersSteps {

    @Then("debo ver mi última orden")
    public void veoUltimaOrden() {
        Assert.assertTrue(new OrdersPage(Hooks.driver).lastOrderVisible(), "No se ve la última orden");
    }
}
