package Upload;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;
import Utils.genericos.CrearUtils;
import Locators.aseguramiento;

import java.nio.file.Path;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class UploadAseguramiento {
    private final aseguramiento.AfiliadosLocatorsAcciones locatorsAfiliadosAcciones;
    private final aseguramiento.CargasMasviasLocatorsUpload locatorsCargasMasivasUpload;
    private final CrearUtils crearUtils;

    public UploadAseguramiento(Page page) {
        this.locatorsAfiliadosAcciones = new aseguramiento.AfiliadosLocatorsAcciones(page);
        this.locatorsCargasMasivasUpload = new aseguramiento.CargasMasviasLocatorsUpload(page);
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

    public void UploadCargasMasivas(Page page) {
        locatorsCargasMasivasUpload.CREAR_ADJUNTO_BUTTON.click();
        System.out.println("Abriendo ventana de Crear Adjuntos...");
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        assertThat(locatorsCargasMasivasUpload.CREAR_ADJUNTO_DIALOG).isVisible();
        locatorsCargasMasivasUpload.AGREGAR_DOCUMENTO_BUTTON.setInputFiles(Path.of("src/main/java/Utils/Archivos/Aseguramiento_CargasMasivas.txt"));
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        locatorsCargasMasivasUpload.CARGAR_BUTTON.click();
    }
}
