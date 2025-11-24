package Acciones.Imprimir;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;
import Utils.genericos.CrearUtils;
import Locators.aseguramiento;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class ImprimirAseguramiento {
    private final aseguramiento.AfiliadosLocatorsAcciones locatorsAfiliadosAcciones;
    private final aseguramiento.PortabilidadLocatorsAcciones locatorsPortabilidadAcciones;
    private final aseguramiento.CertificadoAseguramientoImprimir locatorsCertificadoAseguramiento;
    private final CrearUtils crearUtils;

    public ImprimirAseguramiento(Page page) {
        this.locatorsAfiliadosAcciones = new aseguramiento.AfiliadosLocatorsAcciones(page);
        this.locatorsPortabilidadAcciones = new aseguramiento.PortabilidadLocatorsAcciones(page);
        this.locatorsCertificadoAseguramiento = new aseguramiento.CertificadoAseguramientoImprimir(page);
        this.crearUtils = new CrearUtils(page);
    }

    public void ImprimirAfiliados(Page page) {
        /// NO ESTA TERMINADO ///
        locatorsAfiliadosAcciones.CERTIFICADO_CONTACTOS_BUTTON.click();
        System.out.println("Abiendo ventana de Certificado de Contactos...");
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        assertThat(locatorsAfiliadosAcciones.CERTIFICADO_COTACTOS_VENTANA).isVisible();
        locatorsAfiliadosAcciones.CERTIFICADO_CONTACTOS_CERRAR.click();
        System.out.println("Cerrando ventana de Certificado de Contactos...");
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        assertThat(locatorsAfiliadosAcciones.CERTIFICADO_COTACTOS_VENTANA).not().isVisible();
        System.out.println("✅ Certificado de Contactos validado con éxito.");
    }

    public void ImprimirReportesAfiliado(Page page) {
        locatorsAfiliadosAcciones.REPORTES_BUTTON.click();
        System.out.println("Abriendo ventana de Reportes...");
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        assertThat(locatorsAfiliadosAcciones.REPORTES_VENTANA).isVisible();
        locatorsAfiliadosAcciones.REPORTES_CERRAR.click();
        System.out.println("Cerrando ventana de Reportes...");
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        assertThat(locatorsAfiliadosAcciones.REPORTES_VENTANA).not().isVisible();
        System.out.println("✅ Reportes validado con éxito.");
    }

    public void ImprimirPortabilidad() {
        try {
            System.out.println("Generando formulario de portabilidad...");
            locatorsPortabilidadAcciones.GENERAR_FORMULARIO_PORTABILIDAD_BUTTON.click();
            System.out.println("✅ Proceso 'Generar Formulario' ejecutado");

        } catch (Throwable e) {
            System.err.println("❌ ERROR en el proceso 'Generar Formulario': " + e.getMessage());
        }
    }

    public void ImprimirCertificadoAseguramiento() {
        try {
            System.out.println("Generando formulario de portabilidad...");
            locatorsCertificadoAseguramiento.IMPRIMIR_CERTIFICADO_BUTTON.click();
            System.out.println("✅ Proceso 'Generar Formulario' ejecutado");

        } catch (Throwable e) {
            System.err.println("❌ ERROR en el proceso 'Generar Formulario': " + e.getMessage());
        }
    }
}
