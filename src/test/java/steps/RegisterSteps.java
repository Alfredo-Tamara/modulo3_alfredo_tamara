// src/test/java/steps/RegisterSteps.java
package steps;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;

import org.testng.Assert;
import pages.RegisterPage;

import java.util.UUID;

public class RegisterSteps {

    @When("registro un usuario con email único y password válido")
    public void registroUsuarioEmailUnico() {
        String email = "user_" + UUID.randomUUID().toString().substring(0,8) + "@example.com";
        new RegisterPage(Hooks.driver).register(email, "Password123!");
    }

    @Then("debo ver el mensaje {string}")
    public void deboVerMensaje(String texto) {
        Assert.assertTrue(new RegisterPage(Hooks.driver).toastText().contains(texto),
                "No apareció el mensaje esperado: " + texto);
    }
}
