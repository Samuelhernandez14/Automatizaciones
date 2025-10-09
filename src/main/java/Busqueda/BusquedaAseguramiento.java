package Busqueda;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;
import Utils.genericos.CrearUtils;
import Locators.aseguramiento;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static Utils.execQuery.executeSingleStringQuery;

public class BusquedaAseguramiento {
    private final aseguramiento.ConsultarAfiliadoLocatorsBusqueda locatorsConsultarAfiliadoBusqueda;
    private final CrearUtils crearUtils;

    public BusquedaAseguramiento(Page page) {
        this.locatorsConsultarAfiliadoBusqueda = new aseguramiento.ConsultarAfiliadoLocatorsBusqueda(page);
        this.crearUtils = new CrearUtils(page);
    }

    public void consultarAfiliado(Page page) {
        // Buscar documento
        String documento = executeSingleStringQuery("SELECT numero_documento FROM aseg_afiliados aa ORDER BY RAND() LIMIT 1;");
        crearUtils.fillTextBox(
                documento,
                locatorsConsultarAfiliadoBusqueda.DOCUMENTO_TEXTBOX,
                "Documento"
        );
        locatorsConsultarAfiliadoBusqueda.BUSCAR_BUTTON.click();
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));

        // Confirmar numero de documento
        assertThat(locatorsConsultarAfiliadoBusqueda.VER_BUSCAR_AFILIADO_DIALOG).isVisible();
        System.out.println("✅ La ventana de busqueda de afiliado se abrio exitosamente");
        assertThat(page.locator("div").filter(new Locator.FilterOptions().setHasText(Pattern.compile("^" + documento + "$")))).isVisible();
        System.out.println("✅ Se confirma que el afiliado buscado es el mismo mostrado");

        // Cerrar
        locatorsConsultarAfiliadoBusqueda.CERRAR_BUTTON.click();
    }
}
