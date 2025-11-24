package FiltrosBusquedad;

import Locators.contratacionJuridica;
import Utils.genericos.FiltrosUtils;
import com.microsoft.playwright.Page;

import static Utils.execQuery.executeSingleStringQuery;

public class FiltrosContratacionJuridica {
    private final contratacionJuridica.ProcesosLocatorsFiltros locatorsProcesosFiltros;
    private final FiltrosUtils filtrosUtils;

    public FiltrosContratacionJuridica(Page page) {
        this.locatorsProcesosFiltros = new contratacionJuridica.ProcesosLocatorsFiltros(page);
        this.filtrosUtils = new FiltrosUtils(page);
    }

    public void Procesos() {
        // Nombre
        filtrosUtils.applyAndValidateJustTextField(
                locatorsProcesosFiltros.NOMBRE_TEXTBOX,
                "nombre",
                "//*[@id=\"frmGestion:tablaRegistros_data\"]/tr[1]/td[2]/span[2]",
                "Nombre"
        );
    }
}
