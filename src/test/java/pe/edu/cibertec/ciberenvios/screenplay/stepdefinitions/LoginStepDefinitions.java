package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Login;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IniciarSesion;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class LoginStepDefinitions {

    @When("ingresa sus credenciales {string} y {string}")
    public void ingresaSusCredenciales(String usuario, String clave) {
        theActorInTheSpotlight().attemptsTo(
                IniciarSesion.conCredenciales(usuario, clave)
        );
    }

    @Then("debería ver el saludo {string}")
    public void deberiaVerElSaludo(String saludo) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(InicioPage.LBL_BIENVENIDA, isVisible()).forNoMoreThan(15).seconds(),
                Ensure.that(Login.saludoBienvenida()).isEqualTo(saludo)
        );
    }

    @Then("debería ver el mensaje de error {string}")
    public void deberiaVerElMensajeDeError(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Login.mensajeErrorVisible()).isEqualTo(mensaje)
        );
    }

    @Then("debería permanecer en el login")
    public void deberiaPermanecerEnElLogin() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Login.estaEnLogin()).isTrue()
        );
    }
}
