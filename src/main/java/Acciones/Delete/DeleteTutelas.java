package Acciones.Delete;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import Utils.Utils;

import static Utils.Utils.page;

public class DeleteTutelas {
    public static void deleteTutela(){
        Utils.hacerClicBotonEliminarAleatorio();

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Si"))
                .last()
                .click();
    }

    public static void deletePersonal(){
        page.locator("button[name=\"frmPersonal:tablaRegistros:0:j_idt46\"]").click();

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Si").setExact(true)).click();
    }

    public static void deleteJuzgado(){
        Utils.hacerClicBotonEliminar();

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Si"))
                .last()
                .click();
    }
}
