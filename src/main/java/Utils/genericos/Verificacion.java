package Utils.genericos;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;

import java.nio.file.Path;
import java.nio.file.Paths;

public class Verificacion {
    final Page page;

    public Verificacion(Page page) {
        this.page = page;
    }

    public void screenshot(Locator dialogLocator) {
        String captura = "captura_error_" + System.currentTimeMillis() + ".png";
        String rutaCaptura = "src/main/java/Utils/Screenshots";
        Path Capturas = Paths.get(rutaCaptura, captura);
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        if(dialogLocator.isVisible()) {
            System.out.println("Ha ocurrido un error y no se ha podido completar la prueba");
            page.screenshot(new Page.ScreenshotOptions().setPath(Capturas));
            System.out.println("✅ Captura de pantalla guardada en: " + Capturas);
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Cerrar")).click();
        } else {
            System.out.println("Finaliza la creación de Afiliado");
        }
    }
}
