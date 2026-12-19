package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.questions.Visibility;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

public class Login {

    public static Question<String> titulo() {
        return Text.of(LoginPage.TITULO).describedAs("el título del login");
    }

    public static Question<String> saludoBienvenida() {
        return Text.of(InicioPage.LBL_BIENVENIDA).describedAs("el saludo de bienvenida");
    }

    public static Question<String> mensajeErrorVisible() {
        return (Actor actor) -> {
            if (Visibility.of(LoginPage.ERR_USUARIO).answeredBy(actor)) {
                return Text.of(LoginPage.ERR_USUARIO).answeredBy(actor);
            }
            if (Visibility.of(LoginPage.ERR_CLAVE).answeredBy(actor)) {
                return Text.of(LoginPage.ERR_CLAVE).answeredBy(actor);
            }
            return Text.of(LoginPage.ERR_LOGIN).answeredBy(actor);
        };
    }

    public static Question<Boolean> estaEnLogin() {
        return Visibility.of(LoginPage.BTN_INGRESAR).describedAs("botón ingresar visible");
    }
}
