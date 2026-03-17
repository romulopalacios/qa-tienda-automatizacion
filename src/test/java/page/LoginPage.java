package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // --- LOCALIZADORES ---
    @FindBy(xpath = "//div[@class='user-info']//a")
    private WebElement btnIniciarSesionPrincipal;

    @FindBy(id = "field-email")
    private WebElement txtEmail;

    @FindBy(id = "field-password")
    private WebElement txtPassword;

    @FindBy(id = "submit-login")
    private WebElement btnSubmitLogin;

    @FindBy(xpath = "//a[@class='account']")
    private WebElement lblNombreUsuarioAutenticado;

    // --- CONSTRUCTOR ---
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // --- ACCIONES ---
    public void navegarAlLogin() {
        driver.get("https://qalab.bensg.com/store");
        wait.until(ExpectedConditions.elementToBeClickable(btnIniciarSesionPrincipal)).click();
    }

    public void iniciarSesion(String correo, String clave) {
        wait.until(ExpectedConditions.visibilityOf(txtEmail)).sendKeys(correo);
        txtPassword.sendKeys(clave);
        btnSubmitLogin.click();
    }

    public String obtenerNombreUsuarioAutenticado() {
        return wait.until(ExpectedConditions.visibilityOf(lblNombreUsuarioAutenticado)).getText();
    }
}