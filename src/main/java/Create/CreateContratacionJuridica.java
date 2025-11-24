package Create;

import Locators.contratacionJuridica;
import Utils.genericos.CrearUtils;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;

import java.util.Arrays;
import java.util.List;

import static Utils.execQuery.executeSingleStringQuery;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CreateContratacionJuridica {
    private final contratacionJuridica.ProcesosLocatorsCreate locatorsContratacionJuridicaCreate;
    private final CrearUtils crearUtils;

    public CreateContratacionJuridica(Page page) {
        this.locatorsContratacionJuridicaCreate = new contratacionJuridica.ProcesosLocatorsCreate(page);
        this.crearUtils = new CrearUtils(page);
    }

    public void Procesos(Page page) {
        // Crear
        locatorsContratacionJuridicaCreate.CREAR_BUTTON.click();
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        assertThat(locatorsContratacionJuridicaCreate.CREAR_DIALOG).isVisible();
        System.out.println("Ventana de CREAR abierta exitosamente!");

        // Nombre
        crearUtils.fillTextBox(
                "Proceso" + executeSingleStringQuery("SELECT COUNT(*)  FROM cntj_procesos cp;"),
                locatorsContratacionJuridicaCreate.NOMBRE_TEXTBOX,
                "Nombre"
        );

        // Activo
        locatorsContratacionJuridicaCreate.ACTIVO_BUTTON.click();

        // Tipo proceso
        List<String> tipos = Arrays.asList(
                "Salud", "Administrativo", "Otrosí", "Informes"
        );

        crearUtils.fillDropDownMenu(
                tipos,
                locatorsContratacionJuridicaCreate.TIPO_PROCESO_COMBOBOX,
                "Tipo Proceso"
        );

        // Descripcion
        crearUtils.fillTextBox(
                "Descripcion",
                locatorsContratacionJuridicaCreate.DESCRIPCION_TEXTBOX,
                "Descripcion"
        );

        //Guardar
        locatorsContratacionJuridicaCreate.GUARDAR_BUTTON.click();
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        assertThat(locatorsContratacionJuridicaCreate.CREAR_DIALOG).isHidden();

    }
}
