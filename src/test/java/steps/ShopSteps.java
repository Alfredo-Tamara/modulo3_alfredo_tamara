// src/test/java/steps/ShopSteps.java
package steps;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;

import org.testng.Assert;
import pages.BasketPage;

public class ShopSteps {

    @When("abro la tienda")
    public void abroLaTienda() {
        Hooks.driver.get("https://juice-shop.herokuapp.com/#/search");
        try { new pages.Banners(Hooks.driver).dismissAll(); } catch (Exception ignored) {}
    }

    @When("agrego un producto al carrito")
    public void agregoProductoCarrito() {
        new BasketPage(Hooks.driver).addFirstProductToBasket();
    }

    @When("realizo el checkout usando mi dirección y tarjeta guardadas")
    public void checkoutConGuardados() {
        new BasketPage(Hooks.driver).checkoutWithSavedAddressAndCard();
    }

    @Then("debo ver la confirmación del pedido")
    public void confirmacionPedido() {
        Assert.assertTrue(new BasketPage(Hooks.driver).isOrderConfirmed(), "No se confirmó el pedido");
    }
}

