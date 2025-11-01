package hooks;

import io.cucumber.java.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.Allure;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.Banners;

import java.io.ByteArrayInputStream;
import java.time.Duration;

/**
 * Hooks globales para la automatización del Juice Shop.
 * - Inicializa y cierra el navegador.
 * - Adjunta captura en caso de fallo.
 * - Limpia banners de bienvenida y cookies al inicio.
 */
public class Hooks {

    public static WebDriver driver;

    @BeforeAll
    public static void setupDriver() {
        // Configura automáticamente el driver correcto según tu sistema operativo
        WebDriverManager.chromedriver().setup();
    }

    @Before
    public void abrirNavegador() {
        // Opciones de Chrome
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        // Descomenta esta línea si vas a ejecutar en CI o sin interfaz gráfica:
        // options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().deleteAllCookies();

        // Limpia banners si aparecen al inicio
        driver.get("https://juice-shop.herokuapp.com/");
        new Banners(driver).dismissAll();
    }

    @AfterStep
    public void tomarCapturaEnFallo(Scenario scenario) {
        if (scenario.isFailed()) {
            try {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                Allure.addAttachment("Evidencia de fallo", new ByteArrayInputStream(screenshot));
            } catch (Exception e) {
                System.err.println("No se pudo adjuntar captura: " + e.getMessage());
            }
        }
    }

    @After
    public void cerrarNavegador() {
        if (driver != null) {
            driver.quit();
        }
    }
}


