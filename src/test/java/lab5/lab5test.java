package lab5;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class lab5test {
    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeClass
    public void setup() {
        WebDriverManager.firefoxdriver().setup();

        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--width=1366", "--height=800");
        options.addPreference("intl.accept_languages", "ro-RO,ro,en-US,en"); // optional

        driver = new FirefoxDriver(options);
        wait   = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void test999Search() {
        // 1) Deschide 999.md
        driver.get("https://999.md/");

        // 2) Găsește câmpul de căutare (două variante uzuale pe 999.md)
        By searchLocator = By.cssSelector("input[placeholder='Căutare în anunțuri'], form[role='search'] input");
        WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable(searchLocator));

        // 3) Caută „computer”
        searchBox.clear();
        searchBox.sendKeys("computer", Keys.ENTER);

        // 4) Verifică antetul
        By headerLocator = By.cssSelector("header, [role='banner']");
        WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(headerLocator));
        Assert.assertTrue(header.isDisplayed(), "Antetul 999.md nu este afișat!");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}