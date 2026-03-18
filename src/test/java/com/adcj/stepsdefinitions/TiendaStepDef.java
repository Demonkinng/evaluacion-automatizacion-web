package com.adcj.stepsdefinitions;

import com.adcj.steps.LoginSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

import static com.adcj.core.DriverManager.*;

public class TiendaStepDef {

    private WebDriver driver = getDriver();
    private LoginSteps loginSteps = new LoginSteps(driver);

    @Given("estoy en la página de la tienda")
    public void estoyEnLaPáginaDeLaTienda() {
//        driver.get("https://qalab.bensg.com/store/es/iniciar-sesion");
//        screenShot();
        System.out.println("pass");
    }

    @And("me logueo con mi usuario {string} y clave {string}")
    public void meLogueoConMiUsuarioUsuarioYClaveClave(String usuario, String clave) {
//        loginSteps.ingresoUsuarioYClave(usuario, clave);
//        screenShot();
        System.out.println("pass");
    }

    @When("navego a la categoria <categoria> y subcategoria <subcategoria>")
    public void navegoALaCategoriaCategoriaYSubcategoriaSubcategoria() {
        System.out.println("pass");
    }

    @And("agrego <n_productos> unidades del primer producto al carrito")
    public void agregoN_productosUnidadesDelPrimerProductoAlCarrito() {
        System.out.println("pass");
    }

    @Then("valido en el popup la confirmación del producto agregado")
    public void validoEnElPopupLaConfirmaciónDelProductoAgregado() {
        System.out.println("pass");
    }

    @And("valido en el popup que el monto total sea calculado correctamente")
    public void validoEnElPopupQueElMontoTotalSeaCalculadoCorrectamente() {
        System.out.println("pass");
    }

    @When("finalizo la compra")
    public void finalizoLaCompra() {
        System.out.println("pass");
    }

    @Then("valido el titulo de la pagina del carrito")
    public void validoElTituloDeLaPaginaDelCarrito() {
        System.out.println("pass");
    }

    @And("vuelvo a validar el calculo de precios en el carrito")
    public void vuelvoAValidarElCalculoDePreciosEnElCarrito() {
        System.out.println("pass");
    }
}
