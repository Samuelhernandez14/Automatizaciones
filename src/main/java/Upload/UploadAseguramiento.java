package Upload;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;
import Utils.genericos.CrearUtils;
import Locators.aseguramiento;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class UploadAseguramiento {
    private final aseguramiento.AfiliadosLocatorsAcciones locatorsAfiliadosAcciones;
    private final CrearUtils crearUtils;

    public UploadAseguramiento(Page page) {
        this.locatorsAfiliadosAcciones = new aseguramiento.AfiliadosLocatorsAcciones(page);
        this.crearUtils = new CrearUtils(page);
    }

    public void UploadAfiliado(Page page) {
        locatorsAfiliadosAcciones.ADJUNTOS_BUTTON.click();
        System.out.println("Abriendo ventana de Adjuntos...");
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        assertThat(locatorsAfiliadosAcciones.ADJUNTOS_VENTANA).isVisible();
        locatorsAfiliadosAcciones.ADJUNTOS_CERRAR.click();
        System.out.println("Cerrando ventana de Adjuntos...");
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        assertThat(locatorsAfiliadosAcciones.ADJUNTOS_VENTANA).not().isVisible();
        System.out.println("✅ Adjuntos validado con éxito.");
    }
}
