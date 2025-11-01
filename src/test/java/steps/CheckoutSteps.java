// src/test/java/steps/CheckoutSteps.java
package steps;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.testng.Assert;
import pages.CheckoutPage;

public class CheckoutSteps {

    @When("selecciono dirección y continúo")
    public void seleccionoDireccionYContinuo() {
        new CheckoutPage(Hooks.driver).selectAddressAndContinue();
    }

    @When("selecciono método de entrega y continúo")
    public void seleccionoMetodoDeEntregaYContinuo() {
        new CheckoutPage(Hooks.driver).selectDeliveryAndContinue();
    }

    @When("selecciono tarjeta y continúo")
    public void seleccionoTarjetaYContinuo() {
        new CheckoutPage(Hooks.driver).selectPaymentAndContinue();
    }

    @When("confirmo la orden")
    public void confirmoLaOrden() {
        new CheckoutPage(Hooks.driver).placeOrder();
    }

    @Then("la orden queda confirmada")
    public void laOrdenQuedaConfirmada() {
        Assert.assertTrue(new CheckoutPage(Hooks.driver).orderConfirmed(), "No se confirmó la orden.");
    }
}
