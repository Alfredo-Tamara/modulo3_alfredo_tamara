// src/test/java/steps/CommonSteps.java
package steps;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;



public class CommonSteps {


    @Given("que estoy en {string}")
    public void queEstoyEn(String url) {
        Hooks.driver.get(url);
        try { new pages.Banners(Hooks.driver).dismissAll(); } catch (Exception ignored) {}
    }

    @Given("navego a {string}")
    public void navegoA(String url) {
        Hooks.driver.get(url);
    }
}

