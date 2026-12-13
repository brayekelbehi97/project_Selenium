package Hooks;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class driverManager {

    private static WebDriver driver;

    public static WebDriver getDriver() {
        if (driver == null) {
            // Réglages de Chrome : ne rien proposer d'enregistrer
            Map<String, Object> prefs = new HashMap<>();
            prefs.put("autofill.profile_enabled", false);     // adresses
            prefs.put("autofill.credit_card_enabled", false); // cartes
            prefs.put("credentials_enable_service", false);   // mots de passe
            prefs.put("profile.password_manager_enabled", false);

            ChromeOptions options = new ChromeOptions();
            options.setExperimentalOption("prefs", prefs);

            driver = new ChromeDriver(options); // on passe les réglages à Chrome
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}