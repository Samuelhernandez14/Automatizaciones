package crearFelipe;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import databaseFelipe.Consultas;


import static utilsFelipe.Utils.page;

public class crearRepresetante {
    public static void crearNuevoRepresentante(){
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Crear")).click();

       String nombres= databaseFelipe.Consultas.nombres();
       page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Nombres*")).click();

       page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Nombres*")).fill(nombres);

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Guardar")).click();

    }
}
