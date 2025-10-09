package Acciones.Edit;

import com.github.javafaker.Faker;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import java.util.Locale;


public class EditGestionDelRiesgo {

    private Page page;
    private Faker faker;

    public EditGestionDelRiesgo (Page page) {
        this.page = page;
        this.faker = new Faker(new Locale("es"));

    }

    public void afiliados (){
        page.locator("button[name=\"frmGestion:tablaRegistros:0:j_idt46\"]").click();
        page.locator("[id=\"frmEditar:ENotiSivi\"] span").nth(1).click();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Si")).click();
        page.locator("[id=\"frmEditar:SelEstadoSiviEdit_label\"]").click();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Confirmado")).click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Modificar")).click();
        page.getByText("Se modifico el registro de").click();

    }

}
