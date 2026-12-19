package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.WebDriver;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.RegistroEnvioPage;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegistrarEnvio implements Task {

    private static final Pattern PATRON_CODIGO = Pattern.compile("ENV-\\d+");

    private final Map<String, String> datos;

    public RegistrarEnvio(Map<String, String> datos) {
        this.datos = datos;
    }

    public static RegistrarEnvio conDatos(Map<String, String> datos) {
        return instrumented(RegistrarEnvio.class, datos);
    }

    @Override
    @Step("{0} registra un envío en 3 pasos")
    public <T extends Actor> void performAs(T actor) {
        String entrega = datos.getOrDefault("entrega", "");
        String servicio = datos.getOrDefault("servicio", "");
        String pago = datos.getOrDefault("pago", "");
        String destino = datos.getOrDefault("destino", "");

        actor.attemptsTo(
                WaitUntil.the(InicioPage.BTN_ENVIAR, isVisible()).forNoMoreThan(20).seconds(),
                Click.on(InicioPage.BTN_ENVIAR),
                WaitUntil.the(RegistroEnvioPage.INP_PESO, isVisible()).forNoMoreThan(20).seconds()
        );

        if (!destino.isBlank()) {
            actor.attemptsTo(
                    Click.on(RegistroEnvioPage.SPN_DESTINO),
                    Click.on(AppiumBy.androidUIAutomator("new UiSelector().textContains(\"" + destino + "\")"))
            );
        }

        actor.attemptsTo(
                Enter.theValue(datos.get("peso")).into(RegistroEnvioPage.INP_PESO),
                OcultarTeclado.siEstaVisible()
        );

        if (servicio.toLowerCase().contains("expr")) {
            actor.attemptsTo(Click.on(RegistroEnvioPage.OPC_EXPRES));
        } else {
            actor.attemptsTo(Click.on(RegistroEnvioPage.OPC_ESTANDAR));
        }

        actor.attemptsTo(
                Click.on(RegistroEnvioPage.BTN_CONTINUAR),
                WaitUntil.the(RegistroEnvioPage.INP_DESTINATARIO, isVisible()).forNoMoreThan(20).seconds(),
                Enter.theValue(datos.get("destinatario")).into(RegistroEnvioPage.INP_DESTINATARIO),
                Enter.theValue(datos.get("dni")).into(RegistroEnvioPage.INP_DNI),
                Enter.theValue(datos.get("celular")).into(RegistroEnvioPage.INP_CELULAR),
                OcultarTeclado.siEstaVisible()
        );

        if (entrega.toLowerCase().contains("domicilio")) {
            actor.attemptsTo(
                    Click.on(RegistroEnvioPage.OPC_DOMICILIO),
                    WaitUntil.the(RegistroEnvioPage.INP_DIRECCION, isVisible()).forNoMoreThan(15).seconds(),
                    Enter.theValue(datos.get("direccion")).into(RegistroEnvioPage.INP_DIRECCION),
                    OcultarTeclado.siEstaVisible()
            );
        } else {
            actor.attemptsTo(Click.on(RegistroEnvioPage.OPC_AGENCIA));
        }

        actor.attemptsTo(
                Click.on(RegistroEnvioPage.BTN_CONTINUAR),
                WaitUntil.the(RegistroEnvioPage.INP_CUPON, isVisible()).forNoMoreThan(20).seconds(),
                Enter.theValue(datos.get("cupon")).into(RegistroEnvioPage.INP_CUPON),
                Click.on(RegistroEnvioPage.BTN_APLICAR),
                OcultarTeclado.siEstaVisible()
        );

        if ("Yape".equalsIgnoreCase(pago)) {
            actor.attemptsTo(Click.on(RegistroEnvioPage.OPC_YAPE));
        }

        scrollHastaElFondo(actor);

        actor.attemptsTo(
                WaitUntil.the(RegistroEnvioPage.BTN_PAGAR, isVisible()).forNoMoreThan(25).seconds(),
                Click.on(RegistroEnvioPage.BTN_PAGAR),
                WaitUntil.the(RegistroEnvioPage.BTN_CONFIRMAR_DIALOGO, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(RegistroEnvioPage.BTN_CONFIRMAR_DIALOGO),
                WaitUntil.the(RegistroEnvioPage.LBL_CONSTANCIA_CODIGO, isVisible()).forNoMoreThan(25).seconds()
        );

        String rawCodigo = Text.of(RegistroEnvioPage.LBL_CONSTANCIA_CODIGO).answeredBy(actor).trim();
        Matcher matcher = PATRON_CODIGO.matcher(rawCodigo);
        String codigo = matcher.find() ? matcher.group() : rawCodigo;
        actor.remember("codigoEnvio", codigo);
    }

    private <T extends Actor> void scrollHastaElFondo(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        for (int i = 0; i < 4; i++) {
            try {
                if (RegistroEnvioPage.BTN_PAGAR.resolveFor(actor).isVisible()) {
                    return;
                }
            } catch (Exception ignored) {
                // Continuar intentando scroll
            }
            try {
                driver.findElement(AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true).instance(0)).scrollForward()"
                ));
            } catch (Exception ignored) {
                break;
            }
        }
    }
}
