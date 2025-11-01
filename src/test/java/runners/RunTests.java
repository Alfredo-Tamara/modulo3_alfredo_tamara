package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"steps","hooks"},
        plugin = {
                "pretty",
                // Allure (ya lo tienes en el pom):
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
                // Extent (déjalo comentado si no añadiste la dependencia):
                // ,"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        // Puedes cambiar el tag por @login, @register, etc. o quitarlo para correr todo
        tags = "@sanity",
        monochrome = true
)
public class RunTests extends AbstractTestNGCucumberTests {

    // Necesario para que TestNG recoja los escenarios de Cucumber
    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}


