package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.questions.Visibility;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetalleEnvioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.RegistroEnvioPage;

public class Constancia {

    public static Question<String> total() {
        return Text.of(RegistroEnvioPage.LBL_CONSTANCIA_TOTAL).describedAs("total de la constancia");
    }
}
