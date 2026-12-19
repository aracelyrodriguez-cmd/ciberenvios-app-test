package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.WebDriver;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetalleEnvioPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AnularEnvio implements Task {

    public static AnularEnvio aceptandoDialogo() {
        return instrumented(AnularEnvio.class);
    }

    @Override
    @Step("{0} anula el envío aceptando el diálogo")
    public <T extends Actor> void performAs(T actor) {
        scrollHastaAnular(actor);

        actor.attemptsTo(
                WaitUntil.the(DetalleEnvioPage.BTN_ANULAR, isVisible()).forNoMoreThan(20).seconds(),
                Click.on(DetalleEnvioPage.BTN_ANULAR),
                WaitUntil.the(DetalleEnvioPage.BTN_CONFIRMAR_ANULAR, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(DetalleEnvioPage.BTN_CONFIRMAR_ANULAR)
        );
    }

    private <T extends Actor> void scrollHastaAnular(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        for (int i = 0; i < 3; i++) {
            try {
                if (DetalleEnvioPage.BTN_ANULAR.resolveFor(actor).isVisible()) {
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
