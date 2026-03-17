package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CartPage {

    private WebDriverWait wait;

    @FindBy(xpath = "//h1")
    private WebElement lblTituloCarrito;

    @FindBy(xpath = "//div[contains(@class, 'cart-total')]//*[contains(@class, 'value')]")
    private WebElement lblTotalCarrito;

    public CartPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15)); // Aumentamos a 15s por si la web es lenta
    }

    public String obtenerTituloPagina() {
        return wait.until(ExpectedConditions.visibilityOf(lblTituloCarrito)).getText();
    }

    public String obtenerTotalPrecios() {
        return wait.until(ExpectedConditions.visibilityOf(lblTotalCarrito)).getText();
    }
}