package Acciones.Edit;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;
import Utils.genericos.CrearUtils;
import Locators.aseguramiento;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class EditAseguramiento {
    private final aseguramiento.AfiliadosLocatorsAcciones locatorsAfiliadosAcciones;
    private final aseguramiento.PortabilidadLocatorsAcciones locatorsPortabilidadAcciones;
    private final CrearUtils crearUtils;

    public EditAseguramiento(Page page) {
        this.locatorsAfiliadosAcciones = new aseguramiento.AfiliadosLocatorsAcciones(page);
        this.locatorsPortabilidadAcciones = new aseguramiento.PortabilidadLocatorsAcciones(page);
        this.crearUtils = new CrearUtils(page);
    }

    public void EditAfiliados(Page page) {
        locatorsAfiliadosAcciones.EDITAR_BUTTON.click();
        System.out.println("Abriendo ventana de Realizar Novedad...");
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        assertThat(locatorsAfiliadosAcciones.EDITAR_VENTANA).isVisible();
        locatorsAfiliadosAcciones.EDITAR_CERRAR.click();
        System.out.println("Cerrando ventana de Realizar Novedad...");
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        assertThat(locatorsAfiliadosAcciones.EDITAR_VENTANA).not().isVisible();
        System.out.println("✅ Realizar Novedad validado con éxito.");
    }

    public void EditPortabilidad() {
        try {
            System.out.println("Abriendo la ventana de Editar portabilidad...");
            locatorsPortabilidadAcciones.EDITAR_PORTABILIDAD_BUTTON.click();
            assertThat(locatorsPortabilidadAcciones.EDITAR_PORTABILIDAD_DIALOG).isVisible();
            System.out.println("✅ Ventana de Editar portabilidad validada");
            System.out.println("Cerrando ventana de Editar portabilidad...");
            locatorsPortabilidadAcciones.CERRAR_EDITAR_PORTABILIDAD_BUTTON.click();
            assertThat(locatorsPortabilidadAcciones.EDITAR_PORTABILIDAD_DIALOG).not().isVisible();

        } catch (Throwable e) {
            System.err.println("❌ ERROR en el proceso 'Editar Portabilidad': " + e.getMessage());
        }
    }
}
