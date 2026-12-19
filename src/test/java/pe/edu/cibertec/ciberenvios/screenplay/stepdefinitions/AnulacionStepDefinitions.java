package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.ciberenvios.screenplay.questions.DetalleEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AnularEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvio;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class AnulacionStepDefinitions {

    @When("rastrea el envío {string}")
    public void rastreaElEnvio(String codigo) {
        theActorInTheSpotlight().attemptsTo(RastrearEnvio.conCodigo(codigo.trim()));
    }

    @When("anula el envío aceptando el diálogo")
    public void anulaElEnvioAceptandoElDialogo() {
        theActorInTheSpotlight().attemptsTo(AnularEnvio.aceptandoDialogo());
    }

    @When("intenta anular el envío aceptando el diálogo")
    public void intentaAnularElEnvioAceptandoElDialogo() {
        theActorInTheSpotlight().attemptsTo(AnularEnvio.aceptandoDialogo());
    }

    @Then("debería ver el mensaje de anulación {string}")
    public void deberiaVerElMensajeDeAnulacion(String mensaje) {
        String actual = String.valueOf(DetalleEnvio.mensajeError().answeredBy(theActorInTheSpotlight())).trim();
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(actual).contains(mensaje.trim())
        );
    }
}
