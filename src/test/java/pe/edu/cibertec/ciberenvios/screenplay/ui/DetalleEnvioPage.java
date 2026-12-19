package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class DetalleEnvioPage {

    public static final Target LBL_ESTADO = Target.the("estado del envío")
            .located(AppiumBy.androidUIAutomator(
                    "new UiSelector().textMatches(\"Registrado|En camino|Entregado|Anulado\")"
            ));

    public static final Target LBL_CODIGO = Target.the("código del envío en detalle")
            .located(AppiumBy.androidUIAutomator(
                    "new UiSelector().textMatches(\"ENV-\\\\d+\")"
            ));

    public static final Target BLOQUE_MAPA = Target.the("bloque del mapa")
            .located(AppiumBy.androidUIAutomator(
                    "new UiSelector().textContains(\"OpenStreetMap\")"
            ));

    public static final Target BTN_ANULAR = Target.the("botón anular envío")
            .located(AppiumBy.androidUIAutomator(
                    "new UiSelector().text(\"Anular envío\")"
            ));

    public static final Target BTN_CONFIRMAR_ANULAR = Target.the("confirmar anulación")
            .located(AppiumBy.xpath(
                    "//*[@resource-id='android:id/button1' "
                            + "or @text='Aceptar' or @text='Confirmar' or @text='Sí' or @text='Si' "
                            + "or contains(@text,'Anular') or contains(@content-desc,'Aceptar') or contains(@content-desc,'Confirmar')]"
            ));
    // Evita chocar con el botón "Anular envío" buscando frases típicas de error/restricción
    public static final Target LBL_MENSAJE_ANULACION = Target.the("mensaje de anulación")
            .located(AppiumBy.androidUIAutomator(
                    "new UiSelector().textMatches(\".*(Solo se puede|ya está anulado|no se puede).*\")"
            ));
}
