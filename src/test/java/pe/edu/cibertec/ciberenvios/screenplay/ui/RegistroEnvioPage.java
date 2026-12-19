package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class RegistroEnvioPage {

    public static final Target SPN_DESTINO = Target.the("spinner destino")
            .located(AppiumBy.id("spn_destino"));

    public static final Target INP_PESO = Target.the("campo peso")
            .located(AppiumBy.id("inp_peso"));

    public static final Target OPC_EXPRES = Target.the("opción servicio exprés")
            .located(AppiumBy.id("opc_expres"));

    public static final Target OPC_ESTANDAR = Target.the("opción servicio estándar")
            .located(AppiumBy.id("opc_estandar"));

    public static final Target BTN_CONTINUAR = Target.the("botón continuar")
            .located(AppiumBy.androidUIAutomator(
                    "new UiSelector().resourceIdMatches(\".*btn_continuar\").enabled(true)"
            ));

    public static final Target INP_DESTINATARIO = Target.the("campo destinatario")
            .located(AppiumBy.id("inp_destinatario"));

    public static final Target INP_DNI = Target.the("campo DNI")
            .located(AppiumBy.id("inp_dni"));

    public static final Target INP_CELULAR = Target.the("campo celular")
            .located(AppiumBy.id("inp_celular"));

    public static final Target OPC_DOMICILIO = Target.the("opción entrega a domicilio")
            .located(AppiumBy.id("opc_domicilio"));

    public static final Target OPC_AGENCIA = Target.the("opción entrega en agencia")
            .located(AppiumBy.id("opc_agencia"));

    public static final Target INP_DIRECCION = Target.the("campo dirección")
            .located(AppiumBy.id("inp_direccion"));

    public static final Target INP_CUPON = Target.the("campo cupón")
            .located(AppiumBy.id("inp_cupon"));

    public static final Target BTN_APLICAR = Target.the("botón aplicar cupón")
            .located(AppiumBy.id("btn_aplicar"));

    public static final Target OPC_YAPE = Target.the("opción pago Yape")
            .located(AppiumBy.xpath(
                    "//*[contains(@text,'Yape') or contains(@content-desc,'Yape') or contains(@resource-id,'yape')]"
            ));

    public static final Target BTN_PAGAR = Target.the("botón pagar")
            .located(AppiumBy.xpath(
                    "(//*[contains(@text,'Pagar') or contains(@text,'pagar') or contains(@text,'Confirmar') or contains(@text,'Finalizar') "
                            + "or contains(@content-desc,'Pagar') or contains(@content-desc,'pagar') "
                            + "or contains(@resource-id,'pagar') or contains(@resource-id,'btn_pagar')])[last()]"
            ));

    public static final Target BTN_CONFIRMAR_DIALOGO = Target.the("botón aceptar diálogo")
            .located(AppiumBy.id("android:id/button1"));

    public static final Target LBL_CONSTANCIA_CODIGO = Target.the("código en constancia")
            .located(AppiumBy.xpath(
                    "//*[contains(@text,'ENV-') or contains(@content-desc,'ENV-') or contains(@resource-id,'codigo')]"
            ));

    public static final Target LBL_CONSTANCIA_TOTAL = Target.the("total en constancia")
            .located(AppiumBy.xpath(
                    "//*[contains(@text,'S/') or contains(@content-desc,'S/') or contains(@resource-id,'total')]"
            ));

    public static final Target BTN_SALIR_CONSTANCIA = Target.the("botón volver al inicio")
            .located(AppiumBy.xpath(
                    "//*[contains(@text,'Inicio') or contains(@text,'Volver') or contains(@text,'Aceptar') "
                            + "or contains(@text,'Cerrar') or contains(@text,'Listo') or contains(@text,'Entendido') "
                            + "or contains(@content-desc,'Inicio') or contains(@content-desc,'Volver') "
                            + "or contains(@content-desc,'Navigate up') or contains(@resource-id,'btn_inicio') or contains(@resource-id,'btn_volver')]"
            ));

}
