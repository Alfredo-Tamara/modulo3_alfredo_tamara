// src/test/java/steps/LoginSteps.java
package steps;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;

import io.cucumber.java.es.Y;
import org.testng.Assert;
import pages.LoginPage;

public class LoginSteps {


    @Given("que estoy logueado")
    public void queEstoyLogueado() {
        Hooks.driver.get("https://juice-shop.herokuapp.com/#/login");
        try { new pages.Banners(Hooks.driver).dismissAll(); } catch (Exception ignored) {}
        new LoginPage(Hooks.driver).login("alfredo.tamara@hotmail.com", "123456");
        Assert.assertTrue(new LoginPage(Hooks.driver).accountMenuVisible(), "No se ve el menú de usuario");
    }

    @When("inicio sesión con mis credenciales")
    public void inicioSesionConMisCredenciales() {
        new LoginPage(Hooks.driver).login("alfredo.tamara@hotmail.com", "123456");
    }

    @Then("debo ver el nombre del usuario en la esquina superior")
    public void deboVerUsuario() {
        Assert.assertTrue(new LoginPage(Hooks.driver).accountMenuVisible(),
                "No se visualiza el menú de usuario tras el login");
    }
}

