package Acciones.Gestionar;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;
import Utils.genericos.CrearUtils;
import Locators.cuentasMedicas;

import java.util.List;
import java.util.Objects;

import static Utils.execQuery.executeSingleStringQuery;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class GestionarCuentasMedicas {
    private final cuentasMedicas.AuditoriaLocatorsAcciones locatorsAuditoriaAcciones;
    private final CrearUtils crearUtils;

    public GestionarCuentasMedicas(Page page) {
        this.locatorsAuditoriaAcciones = new cuentasMedicas.AuditoriaLocatorsAcciones(page);
        this.crearUtils = new CrearUtils(page);
    }

    public void Auditoria(Page page) {

        /// GESTIONAR ///
        // Estado Factura
        locatorsAuditoriaAcciones.ESTADO_FACTURA_COMBOBOX.click();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Radicado").setExact(true)).click();
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));

        // Gestionar
        System.out.println("Abriendo la ventana de gestionar...");
        locatorsAuditoriaAcciones.GESTIONAR_BUTTON.click();
        assertThat(locatorsAuditoriaAcciones.GESTIONAR_DIALOG).isVisible();
        System.out.println("✅ Confirmada la apertura de la ventana gestionar");

        // CONCEPTOS CONTABLES
        System.out.println("Abriendo la ventana de gestionar items...");
        locatorsAuditoriaAcciones.GESTIONAR_TODOS_ITEMS_BUTTON.click();
        assertThat(locatorsAuditoriaAcciones.GESTIONAR_ITEMS_DIALOG).isVisible();
        System.out.println("✅ Confirmada la apertura de la ventana tipo de operacion");

        // -- Ventana tipo de operacion
        locatorsAuditoriaAcciones.TIPO_OPERACION_COMBOBOX.click();
        locatorsAuditoriaAcciones.TIPO_OPERACION_OPCION.click();
        locatorsAuditoriaAcciones.REALIZAR_OPERACION_BUTTON.click();
        assertThat(locatorsAuditoriaAcciones.CONFIRMACION_TIPO_OPERACION_DIALOG).isVisible();

        System.out.println("✅ Confirmada la apertura de la ventana de confirmación");
        locatorsAuditoriaAcciones.CONFIRMACION_TIPO_OPREACION_BUTTON.click();
        assertThat(locatorsAuditoriaAcciones.OPERACION_DIALOG).isVisible();
        System.out.println("✅ Confirmada la apertura de la ventana gestionar items");

        // -- Ventana gestionar items
        System.out.println("Abriendo ventana agregar concepto contable...");
        locatorsAuditoriaAcciones.AGREGAR_CONCEPTO_CONTABLE_BUTTON.click();
        assertThat(locatorsAuditoriaAcciones.AGREGAR_CONCEPTO_CONTABLE_DIALOG).isVisible();
        System.out.println("✅ Confirmada la apertura de la ventana agregar concepto contable");

        // Agregar concepto contable
        crearUtils.fillDropDownMenuWithQuery(
                executeSingleStringQuery("SELECT descripcion FROM gn_maestros gm WHERE tipo = 220 AND activo = 1 ORDER BY RAND() LIMIT 1;"),
                locatorsAuditoriaAcciones.CONCEPTO_CONTABLE_COMBOBOX,
                "Concepto contable"
        );

        // Porcentaje
        crearUtils.fillTextBox(
                "100",
                locatorsAuditoriaAcciones.PORCENTAJE_COCEPTO_TEXTBOX,
                "Porcentaje"
        );
        locatorsAuditoriaAcciones.AGREGAR_CONCEPTO_BUTTON.click();

        // -- Agregar motivo glosa
        locatorsAuditoriaAcciones.AGREGAR_MOTIVO_BUTTON.click();
        String motivo1 = crearUtils.fillDropDownMenuWithQuery(
                executeSingleStringQuery("SELECT nombre FROM gn_maestros gm WHERE tipo = 222 AND activo = 1 AND valor != 9 ORDER BY RAND() LIMIT 1;"),
                locatorsAuditoriaAcciones.NOMBRE_MOTIVO_COMBOBOX,
                "Nombre motivo"
        );

        // Nombre motivo especifico
        if (Objects.equals(motivo1, "Facturación")) {
            crearUtils.fillDropDownMenuWithQuery(
                    executeSingleStringQuery("SELECT nombre FROM gn_maestros gm WHERE tipo = 223 AND id BETWEEN 60773 AND 60792 ORDER BY RAND() LIMIT 1;"),
                    locatorsAuditoriaAcciones.NOMBRE_MOTIVO_ESPECIFICO_COMBOBOX,
                    "Nombre motivo especifico"
            );
        } else if (Objects.equals(motivo1, "Tarifas")) {
            crearUtils.fillDropDownMenuWithQuery(
                    executeSingleStringQuery("SELECT nombre FROM gn_maestros gm WHERE tipo = 223 AND id BETWEEN 60793 AND 60807 ORDER BY RAND() LIMIT 1;"),
                    locatorsAuditoriaAcciones.NOMBRE_MOTIVO_ESPECIFICO_COMBOBOX,
                    "Nombre motivo especifico"
            );
        } else if (Objects.equals(motivo1, "Soportes")) {
            crearUtils.fillDropDownMenuWithQuery(
                    executeSingleStringQuery("SELECT nombre FROM gn_maestros gm WHERE tipo = 223 AND id BETWEEN 60808 AND 60830 ORDER BY RAND() LIMIT 1;"),
                    locatorsAuditoriaAcciones.NOMBRE_MOTIVO_ESPECIFICO_COMBOBOX,
                    "Nombre motivo especifico"
            );
        } else if (Objects.equals(motivo1, "Autorización")) {
            crearUtils.fillDropDownMenuWithQuery(
                    executeSingleStringQuery("SELECT nombre FROM gn_maestros gm WHERE tipo = 223 AND id BETWEEN 60831 AND 60843 ORDER BY RAND() LIMIT 1;"),
                    locatorsAuditoriaAcciones.NOMBRE_MOTIVO_ESPECIFICO_COMBOBOX,
                    "Nombre motivo especifico"
            );
        } else if (Objects.equals(motivo1, "Cobertura")) {
            crearUtils.fillDropDownMenuWithQuery(
                    executeSingleStringQuery("SELECT nombre FROM gn_maestros gm WHERE tipo = 223 AND id BETWEEN 60844 AND 60856 ORDER BY RAND() LIMIT 1;"),
                    locatorsAuditoriaAcciones.NOMBRE_MOTIVO_ESPECIFICO_COMBOBOX,
                    "Nombre motivo especifico"
            );
        } else if (Objects.equals(motivo1, "Pertinencia")) {
            crearUtils.fillDropDownMenuWithQuery(
                    executeSingleStringQuery("SELECT nombre FROM gn_maestros gm WHERE tipo = 223 AND id BETWEEN 60857 AND 60868 ORDER BY RAND() LIMIT 1;"),
                    locatorsAuditoriaAcciones.NOMBRE_MOTIVO_ESPECIFICO_COMBOBOX,
                    "Nombre motivo especifico"
            );
        } else if (Objects.equals(motivo1, "Seguimiento a los Acuerdos")) {
            crearUtils.fillDropDownMenuWithQuery(
                    executeSingleStringQuery("SELECT nombre FROM gn_maestros gm WHERE tipo = 223 AND id BETWEEN 60869 AND 60871 ORDER BY RAND() LIMIT 1;"),
                    locatorsAuditoriaAcciones.NOMBRE_MOTIVO_ESPECIFICO_COMBOBOX,
                    "Nombre motivo especifico"
            );
        }

        // Nombre motivo aplicacion
        locatorsAuditoriaAcciones.NOMBRE_MOTIVO_APLICACION_COMBOBOX.click();
        locatorsAuditoriaAcciones.NOMBRE_MOTIVO_APLICACION_OPTION.click();

        // Porcentaje motivo
        crearUtils.fillTextBox(
                "10",
                locatorsAuditoriaAcciones.PORCENTAJE_MOTIVO_TEXTBOX,
                "Porcentaje motivo"
        );

        // Observacion motivo
        crearUtils.fillTextBox(
                "Observacion",
                locatorsAuditoriaAcciones.OBSERVACION_MOTIVO_TEXTBOX,
                "Observacion motivo"
        );

        locatorsAuditoriaAcciones.AGREGAR_MOTIVO_GUARDAR_BUTTON.click();

        // AGREGAR DIAGNOSTICO

        locatorsAuditoriaAcciones.AGREGAR_DIAGNOSTICO_BUTTON.click();

        // Codigo diagnostico
        String codigo = executeSingleStringQuery("SELECT ma_diagnostico_codigo FROM auc_diagnosticos ad ORDER BY RAND() LIMIT 1;");
        crearUtils.fillTextBox(
                codigo,
                locatorsAuditoriaAcciones.CODIGO_TEXTBOX,
                "Codigo diagnostico"
        );
        locatorsAuditoriaAcciones.CODIGO_TEXTBOX.press("Enter");
        page.getByRole(AriaRole.GRIDCELL, new Page.GetByRoleOptions().setName(codigo)).click();

        // Confirmar diagnostico
        locatorsAuditoriaAcciones.AGREGAR_DIAGNOSTICO_GUARDAR_BUTTON.click();

        // Finalizar auditoria
        locatorsAuditoriaAcciones.GUARDAR_CAMBIOS_MASIVOS_BUTTON.click();

        List<String> estadoAuditoria = List.of("Cierre auditoría");
        crearUtils.fillDropDownMenu(
                estadoAuditoria,
                locatorsAuditoriaAcciones.ESTADO_AUDITORIA_COMBOBOX,
                "Estado Auditoria"
        );
        locatorsAuditoriaAcciones.CAMBIAR_ESTADO_BUTTON.click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Realizar Cierre Auditoría")).click();
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Si").setExact(true)).click();
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
    }
}
