package Login;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;

public class Login {

    private Page page;

    public Login(Page page) {
        this.page = page;
    }

    public void realizarLogin() {
        System.out.println("🔐 Realizando login...");

        // Llenar usuario
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Usuario"))
                .click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Usuario"))
                .fill("shernanb");

        // Llenar contraseña y hacer click en ingresar
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Contraseña"))
                .click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Contraseña"))
                .fill("MbxZiC1Q");

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Ingresar"))
                .click();

        // Esperar a que cargue la página principal
        page.waitForLoadState(LoadState.NETWORKIDLE);
        System.out.println("✅ Login exitoso");
    }

    public void navegarAModulo(String nombreModulo, String oP) {
        System.out.println("📂 Navegando a módulo: " + nombreModulo + "...");

        // Click en módulo especificado
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(nombreModulo)).click();

        page.waitForTimeout(500);

        // ⬇️ CAMBIAR ESTAS LÍNEAS ⬇️
        try {
            // Intentar primero con title (para módulos que lo tengan)
            page.getByTitle(oP, new Page.GetByTitleOptions().setExact(true))
                    .click(new Locator.ClickOptions().setTimeout(3000));
        } catch (Exception e) {
            // Si falla, usar texto (para Seguridad y otros)
            page.getByText(oP, new Page.GetByTextOptions().setExact(true)).click();
        }
        // ⬆️ CAMBIAR ESTAS LÍNEAS ⬆️

        // Esperar a que cargue la tabla del módulo
        try {
            page.waitForSelector("[id*='tablaRegistros']", new Page.WaitForSelectorOptions().setTimeout(5000));
            System.out.println("✅ Módulo " + nombreModulo + " cargado correctamente");
        } catch (Exception e) {
            System.out.println("⚠️ Tabla no encontrada, continuando...");
        }
    }


    public void realizarLogin2() {
        System.out.println("🔐 Realizando login...");

        // Llenar usuario
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Usuario"))
                .click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Usuario"))
                .fill("abedoyam");

        // Llenar contraseña y hacer click en ingresar
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Contraseña"))
                .click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Contraseña"))
                .fill("31ca3jqC");

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Ingresar"))
                .click();

        // Esperar a que cargue la página principal
        page.waitForLoadState(LoadState.NETWORKIDLE);
        System.out.println("✅ Login exitoso");
    }
}