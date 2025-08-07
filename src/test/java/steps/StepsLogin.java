package steps;

import org.openqa.selenium.By;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import utils.DriverManager;

public class StepsLogin {

    @Given("el usuario está en la página de login")
    public void usuarioEnLogin() {
        System.out.println("Navegando a la página de login...");
        DriverManager.driver.get("https://the-internet.herokuapp.com/login");
    }

    @When("ingresa {string} y {string}")
    public void ingresarCredenciales(String usuario, String pass) {
        System.out.println("Ingresando credenciales: " + usuario + " / " + pass);
        DriverManager.driver.findElement(By.id("username")).sendKeys(usuario);
        DriverManager.driver.findElement(By.id("password")).sendKeys(pass);
        DriverManager.driver.findElement(By.cssSelector("button[type='submit']")).click();
    }

    @Then("se muestra la pantalla principal")
    public void verificarLoginExitoso() {
        boolean loginCorrecto = DriverManager.driver.getCurrentUrl().contains("/secure");
        assert loginCorrecto : "El login no fue exitoso.";
    }
}
