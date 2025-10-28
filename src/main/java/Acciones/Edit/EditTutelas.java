package Acciones.Edit;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import Utils.Utils;
import Utils.Consultas;
import static Utils.Utils.page;

public class EditTutelas {
    public static void editarTutela() {


        Utils.hacerClicPorSelector("button[name=\"frmTutelas:tablaRegistros:0:j_idt50\"]");

        Utils.hacerClicPorRole(AriaRole.BUTTON, "Editar Estado");

        // Esperar que el modal cargue
        page.waitForTimeout(3000);


        Utils.seleccionarProceso();


        // Esperar que aparezcan las opciones
        page.waitForTimeout(5000);


        Utils.hacerScrollHastaModificar();

        Utils.hacerClicPorRole(AriaRole.BUTTON, "Modificar");

        page.waitForTimeout(5000);

    }
    public static void editarRepresetante(){
        page.locator("[id=\"frmRepresentantes:tablaRegistros:17:j_idt45\"]").click();


        String nombres= Consultas.nombres();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Nombres*")).click();

        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Nombres*")).fill(nombres);

        page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Activo *")).click();

        Utils.seleccionarEstadoActivo();

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Modificar")).click();
    }
}
