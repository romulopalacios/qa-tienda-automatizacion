package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class StorePage {

    private WebDriver driver;
    private WebDriverWait wait;

    // XPath genérico y a prueba de fallos para el primer producto visible
    @FindBy(xpath = "(//article//img)[1]")
    private WebElement primerProducto;

    @FindBy(xpath = "//button[contains(@class, 'touchspin-up')]")
    private WebElement btnAumentarCantidad;

    @FindBy(xpath = "//button[@data-button-action='add-to-cart']")
    private WebElement btnAgregarCarrito;

    @FindBy(id = "myModalLabel")
    private WebElement lblConfirmacionPopup;

    @FindBy(xpath = "//span[@class='subtotal value']")
    private WebElement lblMontoTotalPopup;

    @FindBy(xpath = "//div[@class='cart-content-btn']//a[contains(text(), 'Finalizar compra')]")
    private WebElement btnFinalizarCompraPopup;

    public StorePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15)); // Subimos un poco la espera por si la web va lenta
    }

    public void navegarCategoriaYSubcategoria(String categoria, String subcategoria) {
        String catLower = categoria.toLowerCase();
        String subLower = subcategoria.toLowerCase();

        String xpathCategoria = "//div[@id='_desktop_top_menu']//a[contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '" + catLower + "')]";
        WebElement menuCategoria = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpathCategoria)));
        menuCategoria.click();

        String xpathSubcategoria = "//a[contains(translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '" + subLower + "')]";
        WebElement menuSubcategoria = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpathSubcategoria)));
        menuSubcategoria.click();
    }

    public void agregarPrimerProducto(int cantidad) {
        wait.until(ExpectedConditions.elementToBeClickable(primerProducto)).click();
        for (int i = 1; i < cantidad; i++) {
            wait.until(ExpectedConditions.elementToBeClickable(btnAumentarCantidad)).click();
        }
        btnAgregarCarrito.click();
    }

    public String obtenerMensajeConfirmacionPopup() {
        return wait.until(ExpectedConditions.visibilityOf(lblConfirmacionPopup)).getText();
    }

    public String obtenerMontoTotalPopup() {
        return wait.until(ExpectedConditions.visibilityOf(lblMontoTotalPopup)).getText();
    }

    public void finalizarCompraDesdePopup() {
        wait.until(ExpectedConditions.elementToBeClickable(btnFinalizarCompraPopup)).click();
    }
}