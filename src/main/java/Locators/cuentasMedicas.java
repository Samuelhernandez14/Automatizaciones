package Locators;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class cuentasMedicas {
    public static class AuditoriaLocatorsFiltros {

        // Localizadores
        public final Locator ESTADO_FACTURA_COMBOBOX;
        public final Locator MODALIDAD_CONTRATO_COMBOBOX;
        public final Locator NUMERO_RADICADO_TEXTBOX;
        public final Locator NIT_TEXTBOX;
        public final Locator IPS_TEXTBOX;
        public final Locator NUMERO_FACTURADO;
        public final Locator VERSION_COMBOBOX;
        public final Locator VALOR_FACTURA_TEXTBOX;
        public final Locator VALOR_GLOSA_INICIAL_TEXTBOX;
        public final Locator VALOR_COPAGO_TEXTBOX;
        public final Locator VALOR_PENDIENTE_ACTUAL_TEXTBOX;
        public final Locator ORIGEN_COMBOBOX;
        public final Locator RESPUESTA_IBS_COMBOBOX;

        public AuditoriaLocatorsFiltros(Page page) {
            this.ESTADO_FACTURA_COMBOBOX = page.locator("[id=\"frmConsultaAuditoriaEvento:tablaFacturasAuditar:j_idt56_label\"]");
            this.MODALIDAD_CONTRATO_COMBOBOX = page.locator("[id=\"frmConsultaAuditoriaEvento:tablaFacturasAuditar:j_idt71_label\"]");
            this.NUMERO_RADICADO_TEXTBOX = page.locator("[id=\"frmConsultaAuditoriaEvento:tablaFacturasAuditar:j_idt80_input\"]");
            this.NIT_TEXTBOX = page.locator("[id=\"frmConsultaAuditoriaEvento:tablaFacturasAuditar:j_idt83\"]");
            this.IPS_TEXTBOX = page.locator("[id=\"frmConsultaAuditoriaEvento:tablaFacturasAuditar:j_idt86\"]");
            this.NUMERO_FACTURADO = page.locator("[id=\"frmConsultaAuditoriaEvento:tablaFacturasAuditar:j_idt89\"]");
            this.VERSION_COMBOBOX = page.locator("[id=\"frmConsultaAuditoriaEvento:tablaFacturasAuditar:j_idt95_label\"]");
            this.VALOR_FACTURA_TEXTBOX = page.locator("[id=\"frmConsultaAuditoriaEvento:tablaFacturasAuditar:j_idt103\"]");
            this.VALOR_GLOSA_INICIAL_TEXTBOX = page.locator("[id=\"frmConsultaAuditoriaEvento:tablaFacturasAuditar:j_idt106\"]");
            this.VALOR_COPAGO_TEXTBOX = page.locator("[id=\"frmConsultaAuditoriaEvento:tablaFacturasAuditar:j_idt109\"]");
            this.VALOR_PENDIENTE_ACTUAL_TEXTBOX = page.locator("[id=\"frmConsultaAuditoriaEvento:tablaFacturasAuditar:j_idt112\"]");
            this.ORIGEN_COMBOBOX = page.locator("[id=\"frmConsultaAuditoriaEvento:tablaFacturasAuditar:j_idt121_label\"]");
            this.RESPUESTA_IBS_COMBOBOX = page.locator("[id=\"frmConsultaAuditoriaEvento:tablaFacturasAuditar:j_idt128_label\"]");
        }
    }

    public static class AuditoriaLocatorsAcciones {

        // Localizadores
        public final Locator ESTADO_FACTURA_COMBOBOX;
        public final Locator GESTIONAR_BUTTON;
        public final Locator GESTIONAR_DIALOG;
        public final Locator GESTIONAR_TODOS_ITEMS_BUTTON;
        public final Locator GESTIONAR_ITEMS_DIALOG;
        public final Locator TIPO_OPERACION_COMBOBOX;
        public final Locator TIPO_OPERACION_OPCION;
        public final Locator REALIZAR_OPERACION_BUTTON;
        public final Locator CONFIRMACION_TIPO_OPERACION_DIALOG;
        public final Locator CONFIRMACION_TIPO_OPREACION_BUTTON;
        public final Locator OPERACION_DIALOG;
        public final Locator AGREGAR_CONCEPTO_CONTABLE_BUTTON;
        public final Locator AGREGAR_CONCEPTO_CONTABLE_DIALOG;
        public final Locator CONCEPTO_CONTABLE_COMBOBOX;
        public final Locator PORCENTAJE_COCEPTO_TEXTBOX;
        public final Locator AGREGAR_CONCEPTO_BUTTON;
        public final Locator AGREGAR_MOTIVO_BUTTON;
        public final Locator NOMBRE_MOTIVO_COMBOBOX;
        public final Locator NOMBRE_MOTIVO_ESPECIFICO_COMBOBOX;
        public final Locator NOMBRE_MOTIVO_APLICACION_COMBOBOX;
        public final Locator NOMBRE_MOTIVO_APLICACION_OPTION;
        public final Locator PORCENTAJE_MOTIVO_TEXTBOX;
        public final Locator OBSERVACION_MOTIVO_TEXTBOX;
        public final Locator AGREGAR_MOTIVO_GUARDAR_BUTTON;
        public final Locator AGREGAR_DIAGNOSTICO_BUTTON;
        public final Locator CODIGO_TEXTBOX;
        public final Locator AGREGAR_DIAGNOSTICO_GUARDAR_BUTTON;
        public final Locator GUARDAR_CAMBIOS_MASIVOS_BUTTON;
        public final Locator ESTADO_AUDITORIA_COMBOBOX;
        public final Locator CAMBIAR_ESTADO_BUTTON;
        public final Locator CERRAR_BUTTON;


        public AuditoriaLocatorsAcciones(Page page) {
            this.ESTADO_FACTURA_COMBOBOX = page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Estado factura: activate to")).locator("span").nth(4);
            this.GESTIONAR_BUTTON = page.locator("[id=\"frmConsultaAuditoriaEvento:tablaFacturasAuditar:0:j_idt47\"]");
            this.GESTIONAR_DIALOG = page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName("Gestionar Factura"));
            this.GESTIONAR_TODOS_ITEMS_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Gestión todos los items"));
            this.GESTIONAR_ITEMS_DIALOG = page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName("Selección operación masiva"));
            this.TIPO_OPERACION_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Tipo Operación*"));
            this.TIPO_OPERACION_OPCION = page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Gestión Conceptos/Motivos/"));
            this.REALIZAR_OPERACION_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Realizar Operación"));
            this.CONFIRMACION_TIPO_OPERACION_DIALOG = page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName("Confirmación"));
            this.CONFIRMACION_TIPO_OPREACION_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Continuar"));
            this.OPERACION_DIALOG = page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName("Gestionar Conceptos/Motivos/"));
            this.AGREGAR_CONCEPTO_CONTABLE_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Agregar Concepto Contable"));
            this.AGREGAR_CONCEPTO_CONTABLE_DIALOG = page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName("Agregar Concepto Contable"));
            this.CONCEPTO_CONTABLE_COMBOBOX = page.locator("[id=\"frmAgregarConcepto:j_idt1422_label\"]");
            this.PORCENTAJE_COCEPTO_TEXTBOX = page.locator("[id=\"frmAgregarConcepto:j_idt1436_input\"]");
            this.AGREGAR_CONCEPTO_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Agregar Concepto").setExact(true));
            this.AGREGAR_MOTIVO_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Agregar Motivo"));
            this.NOMBRE_MOTIVO_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Nombre motivo*"));
            this.NOMBRE_MOTIVO_ESPECIFICO_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Nombre motivo específico*"));
            this.NOMBRE_MOTIVO_APLICACION_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Nombre motivo aplicación*"));
            this.NOMBRE_MOTIVO_APLICACION_OPTION = page.locator("//*[@id=\"frmAgregarMotivo:motivoAplSelect_1\"]");
            this.PORCENTAJE_MOTIVO_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Porcentaje*"));
            this.OBSERVACION_MOTIVO_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Observación *"));
            this.AGREGAR_MOTIVO_GUARDAR_BUTTON = page.locator("[id=\"frmAgregarMotivo:j_idt1377\"]");
            this.AGREGAR_DIAGNOSTICO_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Agregar Diagnostico"));
            this.CODIGO_TEXTBOX = page.locator("[id=\"frmDiagnosticoBusqueda:tablaRegistrosDiagnoticos:j_idt2398\"]");
            this.AGREGAR_DIAGNOSTICO_GUARDAR_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Agregar").setExact(true));
            this.GUARDAR_CAMBIOS_MASIVOS_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Guardar Cambios Masivos"));
            this.ESTADO_AUDITORIA_COMBOBOX = page.locator("[id=\"frmGestionar:j_idt481_label\"]");
            this.CAMBIAR_ESTADO_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Cambiar Estado"));
            this.CERRAR_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Cerrar"));
        }
    }
}
