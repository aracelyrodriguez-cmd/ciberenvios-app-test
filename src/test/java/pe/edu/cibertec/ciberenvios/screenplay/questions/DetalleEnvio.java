package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.questions.Visibility;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetalleEnvioPage;

public class DetalleEnvio {

    public static Question<String> estado() {
        return Text.of(DetalleEnvioPage.LBL_ESTADO).describedAs("estado del envío");
    }

    public static Question<String> codigo() {
        return Text.of(DetalleEnvioPage.LBL_CODIGO).describedAs("código del envío");
    }

    public static Question<Boolean> mapaVisible() {
        return Visibility.of(DetalleEnvioPage.BLOQUE_MAPA).describedAs("mapa visible");
    }

    public static Question<String> mensajeError() {
        return Text.of(DetalleEnvioPage.LBL_MENSAJE_ANULACION).describedAs("mensaje de anulación");
    }
}
