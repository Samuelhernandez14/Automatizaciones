package Acciones.Ver;

import Locators.contratacionJuridica;
import com.microsoft.playwright.Page;

import static Utils.execQuery.executeSingleStringQuery;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class VerContratacionJuridica {
    private final contratacionJuridica.ProcesosLocatorsVer locatorsProcesosVer;
    private final contratacionJuridica.ProcesosLocatorsFiltros locatorsProcesosFiltros;

    public VerContratacionJuridica(Page page) {
        this.locatorsProcesosVer = new contratacionJuridica.ProcesosLocatorsVer(page);
        this.locatorsProcesosFiltros = new contratacionJuridica.ProcesosLocatorsFiltros(page);
    }

    public void Procesos() {
        String nombre = "Proceso7";

        // Ver
        locatorsProcesosVer.VER_BUTTON.click();
        assertThat(locatorsProcesosVer.VER_DIALOG).isVisible();
        System.out.println("Se abrió la ventana ver de manera exitosa");

        assertThat(locatorsProcesosVer.VER_ID).containsText(nombre);
        System.out.println("El registro abierto coincide con el buscado");
        locatorsProcesosVer.CERRAR_VER_BUTTON.click();
        assertThat(locatorsProcesosVer.VER_DIALOG).isHidden();
        System.out.println("Ventana emergente cerrada con exito!");
    }
}
