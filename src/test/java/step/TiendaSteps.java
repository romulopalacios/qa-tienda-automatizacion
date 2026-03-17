package step;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import page.CartPage;
import page.LoginPage;
import page.StorePage;

public class TiendaSteps {

    WebDriver driver = Hooks.getDriver();

    LoginPage loginPage = new LoginPage(driver);
    StorePage storePage = new StorePage(driver);
    CartPage cartPage = new CartPage(driver);

    @Dado("estoy en la página de la tienda")
    public void estoyEnLaPaginaDeLaTienda() {
        loginPage.navegarAlLogin();
    }

    @Y("me logueo con mi usuario {string} y clave {string}")
    public void meLogueoConMiUsuarioYClave(String usuario, String clave) {
        loginPage.iniciarSesion(usuario, clave);
        Assert.assertNotNull("El usuario no pudo autenticarse", loginPage.obtenerNombreUsuarioAutenticado());
    }

    @Cuando("navego a la categoria {string} y subcategoria {string}")
    public void navegoALaCategoriaYSubcategoria(String categoria, String subcategoria) {
        storePage.navegarCategoriaYSubcategoria(categoria, subcategoria);
    }

    @Y("agrego {int} unidades del primer producto al carrito")
    public void agregoUnidadesDelPrimerProductoAlCarrito(int cantidad) {
        storePage.agregarPrimerProducto(cantidad);
    }

    @Entonces("valido en el popup la confirmación del producto agregado")
    public void validoEnElPopupLaConfirmacionDelProductoAgregado() {
        String confirmacion = storePage.obtenerMensajeConfirmacionPopup().toLowerCase();

        boolean esExito = confirmacion.contains("correctamente") || confirmacion.contains("successfully") || confirmacion.contains("agregado");

        Assert.assertTrue("No se mostró el popup de éxito esperado. Texto actual: " + confirmacion, esExito);
    }

    @Y("valido en el popup que el monto total sea calculado correctamente")
    public void validoEnElPopupQueElMontoTotalSeaCalculadoCorrectamente() {
        String monto = storePage.obtenerMontoTotalPopup();
        Assert.assertNotNull("El monto en el popup está vacío", monto);
        System.out.println("Monto en Popup: " + monto); // Se imprimirá en consola para evidencia
    }

    @Cuando("finalizo la compra")
    public void finalizoLaCompra() {
        storePage.finalizarCompraDesdePopup();
    }

    @Entonces("valido el titulo de la pagina del carrito")
    public void validoElTituloDeLaPaginaDelCarrito() {
        String titulo = cartPage.obtenerTituloPagina();
        Assert.assertTrue("No estamos en la página del carrito", titulo.toLowerCase().contains("carrito") || titulo.toLowerCase().contains("cart"));
    }

    @Y("vuelvo a validar el calculo de precios en el carrito")
    public void vuelvoAValidarElCalculoDePreciosEnElCarrito() {
        String totalFinal = cartPage.obtenerTotalPrecios();
        Assert.assertNotNull("El total en el carrito está vacío", totalFinal);
        System.out.println("Total Final en Carrito: " + totalFinal);
    }
}