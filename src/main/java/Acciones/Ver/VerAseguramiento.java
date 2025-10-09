package Acciones.Ver;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;
import Utils.genericos.CrearUtils;
import Locators.aseguramiento;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class VerAseguramiento {
        private final aseguramiento.AfiliadosLocatorsAcciones locatorsAfiliadosAcciones;
        private final aseguramiento.PortabilidadLocatorsAcciones locatorsPortabilidadAcciones;
        private final aseguramiento.ConsultarAfiliadoLocatorsBusqueda locatorsConsultarAfiliadoBusqueda;
        private final CrearUtils crearUtils;

        public VerAseguramiento(Page page) {
            this.locatorsAfiliadosAcciones = new aseguramiento.AfiliadosLocatorsAcciones(page);
            this.locatorsPortabilidadAcciones = new aseguramiento.PortabilidadLocatorsAcciones(page);
            this.locatorsConsultarAfiliadoBusqueda = new aseguramiento.ConsultarAfiliadoLocatorsBusqueda(page);
            this.crearUtils = new CrearUtils(page);
        }

    public void verAfiliados(Page page) {
        locatorsAfiliadosAcciones.VER_BUTTON.click();
        System.out.println("Abiendo ventana de Ver Detalles...");
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        assertThat(locatorsAfiliadosAcciones.VER_VENTANA).isVisible();
        locatorsAfiliadosAcciones.VER_CERRAR.click();
        System.out.println("Cerrando ventana de Ver Detalles...");
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        assertThat(locatorsAfiliadosAcciones.VER_VENTANA).not().isVisible();
        System.out.println("✅ Ver Detalles validado con éxito.");
    }

    public void verHistoricoNovedadesAfiliados(Page page) {
        locatorsAfiliadosAcciones.HISTORICO_REGISTRO_NOVEDADES_BUTTON.click();
        System.out.println("Abriendo ventana de Historico Registro Novedades...");
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        assertThat(locatorsAfiliadosAcciones.HISTORICO_REGISTRO_NOVEDADES_VENTANA).isVisible();
        locatorsAfiliadosAcciones.HISTORICO_REGISTRO_NOVEDADES_CERRAR.click();
        System.out.println("Cerrando ventana de Historico Registro Novedades...");
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        assertThat(locatorsAfiliadosAcciones.HISTORICO_REGISTRO_NOVEDADES_VENTANA).not().isVisible();
        System.out.println("✅ Historico Registro Novedades validado con éxito.");
    }

    public void VerPortabilidad() {
        try {
            System.out.println("Abriendo la ventana de visualizacion...");
            locatorsPortabilidadAcciones.VER_PORTABILIDAD_BUTTON.click();
            assertThat(locatorsPortabilidadAcciones.VER_PORTABILIDAD_DIALOG).isVisible();
            System.out.println("✅ Ventana de Ver Portabilidad validada");
            System.out.println("Cerrando ventana de visualizacion...");
            locatorsPortabilidadAcciones.CERRAR_VER_PORTABILIDAD_BUTTON.click();
            assertThat(locatorsPortabilidadAcciones.VER_PORTABILIDAD_DIALOG).not().isVisible();

        } catch (Throwable e) {
            System.err.println("❌ ERROR en el proceso 'Ver Portabilidad': " + e.getMessage());
        }
    }


}
