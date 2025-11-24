package Acciones.Documentos;

import Locators.contratacionJuridica;
import Utils.genericos.CrearUtils;
import com.microsoft.playwright.Page;

import java.util.Arrays;
import java.util.List;

import static Utils.execQuery.executeSingleStringQuery;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class DocumentosContratacionJuridica {
    public final contratacionJuridica.ProcesosLocatorsDocumentos locatorsProcesosDocumentos;
    public final CrearUtils crearUtils;

    public DocumentosContratacionJuridica(Page page) {
        this.locatorsProcesosDocumentos = new contratacionJuridica.ProcesosLocatorsDocumentos(page);
        this.crearUtils = new CrearUtils(page);
    }

    public void Procesos() {
        locatorsProcesosDocumentos.DOCUMENTOS_BUTTON.click();
        assertThat(locatorsProcesosDocumentos.DOCUMENTOS_DIALOG).isVisible();
        System.out.println("La ventana Documentos se abrió Exitosamente!");

        locatorsProcesosDocumentos.AGREGAR_DOCUMENTO_BUTTON.click();
        assertThat(locatorsProcesosDocumentos.CREAR_DOCUMENOTS_DIALOG).isVisible();
        System.out.println("La ventana Crear Documentos se abrió Exitosamente!");

        // Nombre
        crearUtils.fillTextBox(
                "nombre" + executeSingleStringQuery("SELECT COUNT(*) FROM cntj_proceso_documentos cpd ;"),
                locatorsProcesosDocumentos.NOMBRE_TEXTBOX,
                "Nombre"
        );

        // Etapa contratual
        List<String> etapas = Arrays.asList(
                "Precontractual", "Contractual", "Postcontractual"
        );
        crearUtils.fillDropDownMenu(
                etapas,
                locatorsProcesosDocumentos.ETAPA_CONTRACTUAL_COMBOBOX,
                "Etapa contractual"
        );

        // Tipo Documento
        List<String> tipos = Arrays.asList(
                "Generado", "Digitalizado", "Mixto"
        );
        crearUtils.fillDropDownMenu(
                tipos,
                locatorsProcesosDocumentos.TIPO_DOCUMENTO_COMBOBOX,
                "Tipo Documento"
        );

        // Activo
        locatorsProcesosDocumentos.ACTIVO_BUTTON.click();

        // Descripcion
        crearUtils.fillTextBox(
                "Descripcion",
                locatorsProcesosDocumentos.DESCRIPCION_TEXTBOX,
                "Descripcion"
        );

        // Guardar
        locatorsProcesosDocumentos.GUARDAR_BUTTON.click();
        assertThat(locatorsProcesosDocumentos.CREAR_DOCUMENOTS_DIALOG).isHidden();
        System.out.println("Ventana emergente cerrada de manera Exitosa");
        // Cerrar
        locatorsProcesosDocumentos.CERRAR_BUTTON.click();
        assertThat(locatorsProcesosDocumentos.DOCUMENTOS_DIALOG).isHidden();
        System.out.println("Ventana emergente cerrada de manera Exitosa");
    }

}
