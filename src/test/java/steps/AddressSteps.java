// src/test/java/steps/AddressSteps.java
        package steps;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;

import org.testng.Assert;
import pages.AddressPage;

public class AddressSteps {

    @When("agrego una dirección con nombre {string}, móvil {string}, zip {string}, calle {string}, ciudad {string}, estado {string}, país {string}")
    public void agregoDireccion(String nombre, String movil, String zip, String calle, String ciudad, String estado, String pais) {
        AddressPage ap = new AddressPage(Hooks.driver);
        ap.openSaved();
        ap.clickAddAddress();
        ap.addAddress(nombre, movil, zip, calle, ciudad, estado, pais);
    }

    @When("la dirección {string} aparece listada")
    public void laDireccionApareceListada(String fragmento) {
        Assert.assertTrue(new AddressPage(Hooks.driver).addressListed(fragmento), "No aparece la dirección: " + fragmento);
    }
}
