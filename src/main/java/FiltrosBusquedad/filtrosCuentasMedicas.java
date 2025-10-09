package FiltrosBusquedad;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;
import Utils.genericos.FiltrosUtils;
import Locators.cuentasMedicas;

import java.util.Arrays;
import java.util.List;

import static Utils.execQuery.executeSingleStringQuery;

public class filtrosCuentasMedicas {

    private final cuentasMedicas.AuditoriaLocatorsFiltros locatorsAuditoriaFiltros;
    private final FiltrosUtils filtrosUtils;

    public filtrosCuentasMedicas(Page page) {
        this.locatorsAuditoriaFiltros = new cuentasMedicas.AuditoriaLocatorsFiltros(page);
        this.filtrosUtils = new FiltrosUtils(page);
    }

    public void Auditoria(Page page) {
        // Estado factura
        List<String> estadoFactura = Arrays.asList(
                "Radicado", "Radicado - Espera SAP (M1)", "En Auditoría",
                "Auditada-Glosada", "Devuelta", "Devuelta - Espera SAP (DEV)",
                "Auditada - Espera SAP (M2)", "Auditada", "--"
        );
        filtrosUtils.applyAndValidateDropdownFilter(
                estadoFactura,
                locatorsAuditoriaFiltros.ESTADO_FACTURA_COMBOBOX,
                "//*[@id=\"frmConsultaAuditoriaEvento:tablaFacturasAuditar_data\"]/tr[1]/td[3]/span[2]",
                "Estado Factura"
        );

        // Modalidad contrato

        List<String> modalidadContrato = Arrays.asList(
                "Capita", "Covid", "Evento", "Pago Global Prospectivo",
                "Paquetes", "--"
        );
        filtrosUtils.applyAndValidateDropdownFilter(
                modalidadContrato,
                locatorsAuditoriaFiltros.MODALIDAD_CONTRATO_COMBOBOX,
                "//*[@id=\"frmConsultaAuditoriaEvento:tablaFacturasAuditar_data\"]/tr[1]/td[5]/span",
                "Modalidad Contrato"
        );

        // Numero radicado
        filtrosUtils.applyAndValidateJustTextField(
                locatorsAuditoriaFiltros.NUMERO_RADICADO_TEXTBOX,
                executeSingleStringQuery("SELECT numero_radicado  FROM cm_facturas cf WHERE numero_radicado IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmConsultaAuditoriaEvento:tablaFacturasAuditar_data\"]/tr[1]/td[6]/span[2]",
                "Numero Radicado"
        );
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Cerrar")).click();
        page.locator("#overlay").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));

        // Nit
        filtrosUtils.applyAndValidateJustTextField(
                locatorsAuditoriaFiltros.NIT_TEXTBOX,
                executeSingleStringQuery("SELECT nit FROM cm_facturas cf WHERE nit IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmConsultaAuditoriaEvento:tablaFacturasAuditar_data\"]/tr[1]/td[7]/span[2]",
                "Nit"
        );

        // IPS
        filtrosUtils.applyAndValidateJustTextField(
                locatorsAuditoriaFiltros.IPS_TEXTBOX,
                executeSingleStringQuery("SELECT ips FROM cm_facturas cf WHERE ips IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmConsultaAuditoriaEvento:tablaFacturasAuditar_data\"]/tr[5]/td[8]/span[2]",
                "IPS"
        );

        // Numero facturado
        filtrosUtils.applyAndValidateJustTextField(
                locatorsAuditoriaFiltros.NUMERO_FACTURADO,
                executeSingleStringQuery("SELECT numero_facturado FROM cm_facturas cf WHERE numero_facturado IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmConsultaAuditoriaEvento:tablaFacturasAuditar_data\"]/tr[1]/td[9]/span[2]",
                "Numero facturado"
        );

        // Version
        List<String> verisones = Arrays.asList(
                "3047", "2284", "--"
        );
        filtrosUtils.applyAndValidateDropdownFilter(
                verisones,
                locatorsAuditoriaFiltros.VERSION_COMBOBOX,
                "//*[@id=\"frmConsultaAuditoriaEvento:tablaFacturasAuditar_data\"]/tr[1]/td[11]/span[2]",
                "Version"
        );

        // Valor factura
        filtrosUtils.applyAndValidateJustTextField(
                locatorsAuditoriaFiltros.VALOR_FACTURA_TEXTBOX,
                executeSingleStringQuery("SELECT valor_factura FROM cm_facturas cf WHERE valor_factura IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmConsultaAuditoriaEvento:tablaFacturasAuditar_data\"]/tr[1]/td[13]/span[2]",
                "Valor factura"
        );

        // Valor glosa inicial
        filtrosUtils.applyAndValidateJustTextField(
                locatorsAuditoriaFiltros.VALOR_GLOSA_INICIAL_TEXTBOX,
                executeSingleStringQuery("SELECT valor_inicial_glosa FROM cm_facturas cf WHERE valor_inicial_glosa IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmConsultaAuditoriaEvento:tablaFacturasAuditar_data\"]/tr[1]/td[14]/span[2]",
                "Valor glosa incial"
        );

        // Valor copago
        filtrosUtils.applyAndValidateJustTextField(
                locatorsAuditoriaFiltros.VALOR_COPAGO_TEXTBOX,
                executeSingleStringQuery("SELECT valor_copago FROM cm_facturas cf WHERE valor_copago IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmConsultaAuditoriaEvento:tablaFacturasAuditar_data\"]/tr[1]/td[15]/span[2]",
                "Valor copago"
        );

        // Valor pendiente actual
        filtrosUtils.applyAndValidateJustTextField(
                locatorsAuditoriaFiltros.VALOR_PENDIENTE_ACTUAL_TEXTBOX,
                executeSingleStringQuery("SELECT valor_pendiente_actual FROM cm_facturas cf WHERE valor_pendiente_actual IS NOT NULL ORDER BY RAND() LIMIT 1;"),
                "//*[@id=\"frmConsultaAuditoriaEvento:tablaFacturasAuditar_data\"]/tr[1]/td[16]/span[2]",
                "Valor pendiente actual"
        );

        // Origen
        List<String> origenes = Arrays.asList(
                "IntraSavia", "SomosMas", "Conexiones", "--"
        );
        filtrosUtils.applyAndValidateDropdownFilter(
                origenes,
                locatorsAuditoriaFiltros.ORIGEN_COMBOBOX,
                "//*[@id=\"frmConsultaAuditoriaEvento:tablaFacturasAuditar_data\"]/tr[1]/td[20]/span[2]",
                "Origen"
        );

        // Respuesta IPS
        List<String> respuestas = Arrays.asList(
                "Si", "No", "--"
        );
        filtrosUtils.applyAndValidateDropdownFilter(
                respuestas,
                locatorsAuditoriaFiltros.RESPUESTA_IBS_COMBOBOX,
                "//*[@id=\"frmConsultaAuditoriaEvento:tablaFacturasAuditar_data\"]/tr[1]/td[21]/span[2]",
                "Respuesta IPS"
        );
    }
}
