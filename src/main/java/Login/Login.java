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
                .fill("dpiedrar");

        // Llenar contraseña y hacer click en ingresar
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Contraseña"))
                .click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Contraseña"))
                .fill("i0BnXmZr");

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
        page.getByTitle(oP, new Page.GetByTitleOptions().setExact(true)).click();

        // Esperar a que cargue la tabla del módulo
        // page.waitForSelector("[id*='tablaRegistros']", new Page.WaitForSelectorOptions().setTimeout(5000));
        System.out.println("✅ Módulo " + nombreModulo + " cargado correctamente");
    }

    public void navegarAModuloURL(String nombreModulo, String oP) {
        // Click en el módulo especificado
        String url = String.format("http://10.250.3.66:8080/savia/%s/%s.faces", nombreModulo,oP);
        page.navigate(url);
        System.out.println("✅ Módulo " + nombreModulo + " cargado correctamente");

    }
    public void navegarAModuloURL(String nombreModulo, String oP) {
        // Click en el módulo especificado
        String url = String.format("http://10.250.3.66:8080/savia/%s/%s.faces", nombreModulo,oP);
        page.navigate(url);
        System.out.println("✅ Módulo " + nombreModulo + " cargado correctamente");
    }
}