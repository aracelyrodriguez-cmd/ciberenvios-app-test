package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Constancia;
import pe.edu.cibertec.ciberenvios.screenplay.questions.DetalleEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IniciarSesion;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RegistrarEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.RegistroEnvioPage;

import java.util.Map;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class EnviosStepDefinitions {

    @Given("que {actor} ingresó a CiberEnvíos")
    public void queIngresoACiberEnvios(Actor actor) {
        actor.attemptsTo(
                IniciarSesion.conCredenciales("ana", "Cibertec123"),
                WaitUntil.the(InicioPage.LBL_BIENVENIDA, isVisible()).forNoMoreThan(15).seconds()
        );
    }

    @When("registra un envío con los siguientes datos")
    public void registraUnEnvioConLosSiguientesDatos(DataTable tabla) {
        Map<String, String> datos = tabla.asMap(String.class, String.class);
        theActorInTheSpotlight().attemptsTo(RegistrarEnvio.conDatos(datos));
    }

    @Then("debería recibir una constancia por {string}")
    public void deberiaRecibirUnaConstanciaPor(String montoEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Constancia.total()).isEqualTo(montoEsperado)
        );
    }

    @When("rastrea el envío con el código recibido")
    public void rastreaElEnvioConElCodigoRecibido() {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(RegistroEnvioPage.BTN_SALIR_CONSTANCIA, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(RegistroEnvioPage.BTN_SALIR_CONSTANCIA),
                RastrearEnvio.porCodigoRecordado()
        );
    }

    @Then("el envío debería estar {string}")
    public void elEnvioDeberiaEstar(String estadoEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(DetalleEnvio.estado()).isEqualTo(estadoEsperado)
        );
    }

    @Then("el detalle debería mostrar el código de la constancia")
    public void elDetalleDeberiaMostrarElCodigoDeLaConstancia() {
        Actor actor = theActorInTheSpotlight();
        String codigo = actor.recall("codigoEnvio");
        actor.attemptsTo(Ensure.that(DetalleEnvio.codigo()).isEqualTo(codigo));
    }

    @Then("debería ver el mapa de la ruta")
    public void deberiaVerElMapaDeLaRuta() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(DetalleEnvio.mapaVisible()).isTrue()
        );
    }
}
