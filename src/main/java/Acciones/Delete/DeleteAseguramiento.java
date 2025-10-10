package Acciones.Delete;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;
import Utils.genericos.CrearUtils;
import Locators.aseguramiento;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class DeleteAseguramiento {
    private final aseguramiento.AfiliadosLocatorsAcciones locatorsAfiliadosAcciones;
    private final aseguramiento.PortabilidadLocatorsAcciones locatorsPortabilidadAcciones;
    private final CrearUtils crearUtils;

    public DeleteAseguramiento(Page page) {
        this.locatorsAfiliadosAcciones = new aseguramiento.AfiliadosLocatorsAcciones(page);
        this.locatorsPortabilidadAcciones = new aseguramiento.PortabilidadLocatorsAcciones(page);
        this.crearUtils = new CrearUtils(page);
    }

    public void DeleteAfiliados(Page page) {
        locatorsAfiliadosAcciones.BORRAR_BUTTON.click();
        System.out.println("Abriendo ventana de Borrar...");
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        assertThat(locatorsAfiliadosAcciones.BORRAR_VENTANA).isVisible();
        locatorsAfiliadosAcciones.BORRAR_CONFIRMACION_BUTTON.click();
        System.out.println("Borrando...");
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        assertThat(locatorsAfiliadosAcciones.BORRAR_VENTANA).not().isVisible();
        System.out.println("✅ Borrar validado con éxito.");
    }

    public void DeletePortabilidad() {
        try {
            System.out.println("Abriendo la ventana de Borrar portabilidad...");
            locatorsPortabilidadAcciones.BORRAR_PORTABILIDAD_BUTTON.click();
            assertThat(locatorsPortabilidadAcciones.BORRAR_PORTABILIDAD_DIALOG).isVisible();
            System.out.println("✅ Ventana de Borrar portabilidad validada");
            System.out.println("Confirmando Borrar portabilidad...");
            locatorsPortabilidadAcciones.CONFIRMAR_BORRAR_BUTTON.click();

        } catch (Throwable e) {
            System.err.println("❌ ERROR en el proceso 'Borrar Portabilidad': " + e.getMessage());
        }
    }
}
