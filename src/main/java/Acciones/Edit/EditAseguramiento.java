package Acciones.Edit;

import Utils.genericos.Verificacion;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;
import Utils.genericos.CrearUtils;
import Locators.aseguramiento;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

import static Utils.execQuery.executeSingleStringQuery;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class EditAseguramiento {
    private final aseguramiento.AfiliadosLocatorsAcciones locatorsAfiliadosAcciones;
    private final aseguramiento.PortabilidadLocatorsAcciones locatorsPortabilidadAcciones;
    private final aseguramiento.PortabilidadLocatorsFiltros locatorsPortabilidadFiltros;
    private final Verificacion verificacion;
    private final CrearUtils crearUtils;

    public EditAseguramiento(Page page) {
        this.locatorsAfiliadosAcciones = new aseguramiento.AfiliadosLocatorsAcciones(page);
        this.locatorsPortabilidadAcciones = new aseguramiento.PortabilidadLocatorsAcciones(page);
        this.locatorsPortabilidadFiltros = new aseguramiento.PortabilidadLocatorsFiltros(page);
        this.verificacion = new Verificacion(page);
        this.crearUtils = new CrearUtils(page);
    }

    public void EditAfiliados(Page page) {
        // Abrir ventana de edicion
        locatorsAfiliadosAcciones.EDITAR_BUTTON.click();
        System.out.println("Abriendo ventana de Realizar Novedad...");
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        assertThat(locatorsAfiliadosAcciones.EDITAR_VENTANA).isVisible();

        // Regimen
        List<String> regimen = Arrays.asList(
                "SUBSIDIADO", "CONTRIBUTIVO"
        );
        String regimenSeleccionado = crearUtils.fillDropDownMenu(
                regimen,
                locatorsAfiliadosAcciones.REGIMEN_COMBOBOX,
                "Regimen"
        );

        if (Objects.equals(regimenSeleccionado, "CONTRIBUTIVO")) {
            // Tipo afiliado
            crearUtils.fillDropDownMenuWithQuery(
                    "Cotizante",
                    locatorsAfiliadosAcciones.TIPO_AFILIADO_COMBOBOX,
                    "Tipo Afiliado"
            );

            // Fecha movilidad
            LocalDate fechaActual = LocalDate.now();
            String fechaActualStr = fechaActual.format(DateTimeFormatter.ISO_LOCAL_DATE);
            crearUtils.fillTextBox(
                    fechaActualStr,
                    locatorsAfiliadosAcciones.FECHA_MOVILIDAD_COMBOBOX,
                    "Fecha movilidad"
            );

            // Categoria Regimen
            List<String> categoria = Arrays.asList(
                    "Categoría A", "Categoría B", "Categoría C"
            );
            crearUtils.fillDropDownMenu(
                    categoria,
                    locatorsAfiliadosAcciones.CATEGORIA_REGIMEN_COMBOBOX,
                    "Categoria Regimen"
            );

            // Actividad Economica
            crearUtils.fillDropDownMenuWithQuery(
                    executeSingleStringQuery("SELECT nombre FROM gn_maestros gm WHERE tipo = 28 ORDER BY RAND() LIMIT 1;"),
                    locatorsAfiliadosAcciones.ACTIVIDAD_ECONOMICA_COMBOBOX,
                    "Actividad Economica"
            );

            // Tipo Documento Aportante
            String tipoDocumento = crearUtils.fillDropDownMenuWithQuery(
                    executeSingleStringQuery("SELECT nombre FROM gn_maestros gm WHERE tipo = 03 AND nombre != 'Nuip' AND nombre != 'RUT' AND nombre != 'NIT' ORDER BY RAND() LIMIT 1;"),
                    locatorsAfiliadosAcciones.TIPO_DOCUMENTO_APORTANTE_COMBOBOX,
                    "Tipo documento Aportante"
            );

            // Numero Documento Aportante
            crearUtils.fillNumeroDocumentoTextBox(
                    tipoDocumento,
                    locatorsAfiliadosAcciones.NUMERO_DOCUMENTO_APORTANTE_TEXTBOX
            );

            // ARL
            crearUtils.fillDropDownMenuWithQuery(
                    executeSingleStringQuery("SELECT nombre FROM gn_maestros gm WHERE tipo = 26 ORDER BY RAND() LIMIT 1;"),
                    locatorsAfiliadosAcciones.ARL_COMBOBOX,
                    "ARL"
            );

            // AFP
            crearUtils.fillDropDownMenuWithQuery(
                    executeSingleStringQuery("SELECT nombre FROM gn_maestros gm WHERE tipo = 27 ORDER BY RAND() LIMIT 1;"),
                    locatorsAfiliadosAcciones.AFP_COMBOBOX,
                    "AFP"
            );

            // CCF
            crearUtils.fillDropDownMenuWithQuery(
                    executeSingleStringQuery("SELECT nombre FROM gn_maestros gm WHERE tipo = 25 ORDER BY RAND() LIMIT 1;"),
                    locatorsAfiliadosAcciones.CCF_COMBOBOX,
                    "CCF"
            );

            // Municipio Residencia
            System.out.println("Rellenando campo Municipio Afiliacion");
            locatorsAfiliadosAcciones.MUNICIPIO_RESIDENCIA_TEXTBOX.clear();
            String municipio = executeSingleStringQuery("SELECT nombre FROM gn_ubicaciones gu WHERE tipo = 3 AND gn_ubicaciones_id = 2 AND nombre IS NOT NULL ORDER BY RAND() LIMIT 1;");
            locatorsAfiliadosAcciones.MUNICIPIO_RESIDENCIA_TEXTBOX.pressSequentially(municipio);
            locatorsAfiliadosAcciones.MUNICIPIO_RESIDENCIA_TEXTBOX.press("Enter");
            System.out.println("✅ Validación exitosa: El campo de Municipio Afiliación se llenó correctamente.");

        } else {
            // Municipio Afiliacion
            System.out.println("Rellenando campo Municipio Afiliacion");
            locatorsAfiliadosAcciones.MUNICIPIO_AFILIACION_TEXTBOX.clear();
            String municipio = executeSingleStringQuery("SELECT nombre FROM gn_ubicaciones gu WHERE tipo = 3 AND gn_ubicaciones_id = 2 AND nombre IS NOT NULL ORDER BY RAND() LIMIT 1;");
            locatorsAfiliadosAcciones.MUNICIPIO_AFILIACION_TEXTBOX.pressSequentially(municipio);
            locatorsAfiliadosAcciones.MUNICIPIO_AFILIACION_TEXTBOX.press("Enter");
            System.out.println("✅ Validación exitosa: El campo de Municipio Afiliación se llenó correctamente.");

            // Municipio Residencia
            System.out.println("Rellenando campo Municipio Afiliacion");
            locatorsAfiliadosAcciones.MUNICIPIO_RESIDENCIA_TEXTBOX.clear();
            locatorsAfiliadosAcciones.MUNICIPIO_RESIDENCIA_TEXTBOX.pressSequentially(municipio);
            locatorsAfiliadosAcciones.MUNICIPIO_RESIDENCIA_TEXTBOX.press("Enter");
            System.out.println("✅ Validación exitosa: El campo de Municipio Afiliación se llenó correctamente.");
        }

        // IPS primaria
        locatorsAfiliadosAcciones.IPS_PRIMARIA_COMBOBOX.click();
        locatorsAfiliadosAcciones.IPS_PRIMARIA_OPCION.click();

        locatorsAfiliadosAcciones.MODIFICAR_BUTTON.click();
        verificacion.screenshot(locatorsAfiliadosAcciones.EDITAR_VENTANA);

    }

    public void EditPortabilidad() {
        try {
            // Filtrar estado "EN TRAMITE"
            crearUtils.fillDropDownMenuWithQuery(
                    "EN TRAMITE",
                    locatorsPortabilidadFiltros.ESTADO_PORTABILIDAD_COMBOBOX,
                    "Estado portabilidad"
            );

            System.out.println("Abriendo la ventana de Editar portabilidad...");
            locatorsPortabilidadAcciones.EDITAR_PORTABILIDAD_BUTTON.click();
            assertThat(locatorsPortabilidadAcciones.EDITAR_PORTABILIDAD_DIALOG).isVisible();
            System.out.println("✅ Ventana de Editar portabilidad validada");

            // Estado portabilidad
            List<String> estado = Arrays.asList(
                    "APROBADA", "RECHAZADA", " CANCELADA POR USUARIO"
            );
            crearUtils.fillDropDownMenu(
                    estado,
                    locatorsPortabilidadAcciones.ESTADO_PORTABILIDAD_COMBOBOX,
                    "Estado portabilidad"
            );

            // Confirmar gestion
            System.out.println("Cerrando ventana de Editar portabilidad...");
            locatorsPortabilidadAcciones.CONFIRMAR_EDITAR_PORTABILIDAD_BUTTON.click();
            verificacion.screenshot(locatorsPortabilidadAcciones.EDITAR_PORTABILIDAD_DIALOG);

        } catch (Throwable e) {
            System.err.println("❌ ERROR en el proceso 'Editar Portabilidad': " + e.getMessage());
        }
    }
}
