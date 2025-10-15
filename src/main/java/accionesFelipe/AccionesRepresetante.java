package accionesFelipe;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import databaseFelipe.Consultas;
import utilsFelipe.Utils;


import static utilsFelipe.Utils.page;

public class AccionesRepresetante {
    public static void editarRepresetante(){
        page.locator("[id=\"frmRepresentantes:tablaRegistros:17:j_idt45\"]").click();


        String nombres= databaseFelipe.Consultas.nombres();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Nombres*")).click();

        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Nombres*")).fill(nombres);

        page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Activo*")).click();

        Utils.seleccionarEstadoActivo();

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Modificar")).click();
    }
}
