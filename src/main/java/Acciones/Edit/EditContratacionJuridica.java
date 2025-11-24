package Acciones.Edit;

import Locators.contratacionJuridica;
import Utils.genericos.CrearUtils;
import Utils.genericos.FiltrosUtils;
import com.microsoft.playwright.Page;

import java.util.Arrays;
import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class EditContratacionJuridica {
    private final contratacionJuridica.ProcesosLocatorsEdit locatorsProcesosEdit;
    private final contratacionJuridica.ProcesosLocatorsFiltros locatorsProcesosFiltros;
    private final CrearUtils crearUtils;

    public EditContratacionJuridica(Page page) {
        this.locatorsProcesosEdit = new contratacionJuridica.ProcesosLocatorsEdit(page);
        this.locatorsProcesosFiltros = new contratacionJuridica.ProcesosLocatorsFiltros(page);
        this.crearUtils = new CrearUtils(page);
    }

    public void Procesos() {
        // Abrir ventana
        locatorsProcesosEdit.EDIT_BUTTON.click();
        assertThat(locatorsProcesosEdit.EDIT_DIALOG).isVisible();
        System.out.println("La ventana Editar se abrió exitosamente!");

        // Tipo proceso
        List<String> tipos = Arrays.asList(
                "Salud", "Administrativo", "Otrosí", "Informes"
        );
        crearUtils.fillDropDownMenu(
                tipos,
                locatorsProcesosEdit.TIPO_PROCESO_COMBOBOX,
                "Tipo Proceso"
        );

        locatorsProcesosEdit.GUARDAR_BUTTON.click();
        assertThat(locatorsProcesosEdit.EDIT_DIALOG).isHidden();
        System.out.println("La ventana Editar se cerró exitosamente!");
    }
}
