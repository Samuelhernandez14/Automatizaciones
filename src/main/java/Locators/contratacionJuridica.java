package Locators;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class contratacionJuridica {
    public static class ProcesosLocatorsFiltros {

        public final Locator NOMBRE_TEXTBOX;

        public ProcesosLocatorsFiltros(Page page) {
            this.NOMBRE_TEXTBOX = page.locator("[id=\"frmGestion:tablaRegistros:j_idt47\"]");
        }
    }
    
    public static class ProcesosLocatorsCreate {

        public final Locator CREAR_BUTTON;
        public final Locator CREAR_DIALOG;
        public final Locator NOMBRE_TEXTBOX;
        public final Locator ACTIVO_BUTTON;
        public final Locator TIPO_PROCESO_COMBOBOX;
        public final Locator DESCRIPCION_TEXTBOX;
        public final Locator GUARDAR_BUTTON;
        
        public ProcesosLocatorsCreate(Page page) {
            this.CREAR_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" Crear"));
            this.CREAR_DIALOG = page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName("Crear"));
            this.NOMBRE_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Nombre *"));
            this.ACTIVO_BUTTON = page.getByLabel("Información del proceso").getByText("No", new Locator.GetByTextOptions().setExact(true));
            this.TIPO_PROCESO_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Tipo Proceso*"));
            this.DESCRIPCION_TEXTBOX = page.locator("[id=\"frmCrear:cdescripcion\"]");
            this.GUARDAR_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Guardar"));
        }
    }

    public static class ProcesosLocatorsVer {

        public final Locator VER_BUTTON;
        public final Locator VER_DIALOG;
        public final Locator VER_ID;
        public final Locator CERRAR_VER_BUTTON;

        public ProcesosLocatorsVer(Page page) {
            this.VER_BUTTON = page.locator("//*[@id=\"frmGestion:tablaRegistros:0:j_idt41\"]");
            this.VER_DIALOG = page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName("Ver"));
            this.VER_ID = page.locator("//*[@id=\"frmVer:panelVer_content\"]/div[1]/div[4]");
            this.CERRAR_VER_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Cerrar"));
        }
    }

    public static class ProcesosLocatorsEdit {

        public final Locator EDIT_BUTTON;
        public final Locator EDIT_DIALOG;
        public final Locator NOMBRE_TEXTBOX;
        public final Locator ACTIVO_BUTTON;
        public final Locator TIPO_PROCESO_COMBOBOX;
        public final Locator DESCRIPCION_TEXTBOX;
        public final Locator GUARDAR_BUTTON;

        public ProcesosLocatorsEdit(Page page) {
            this.EDIT_BUTTON = page.locator("//*[@id=\"frmGestion:tablaRegistros:0:j_idt42\"]");
            this.EDIT_DIALOG = page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName("Editar"));
            this.NOMBRE_TEXTBOX = page.locator("[id=\"frmEditar:ccodigo\"]");
            this.ACTIVO_BUTTON = page.getByLabel("Información del proceso").getByText("Si");
            this.TIPO_PROCESO_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Tipo Proceso*"));
            this.DESCRIPCION_TEXTBOX = page.getByLabel("Información del proceso").getByText("Descripcion");
            this.GUARDAR_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Guardar"));
        }
    }

    public static class ProcesosLocatorsDocumentos {

        public final Locator DOCUMENTOS_BUTTON;
        public final Locator DOCUMENTOS_DIALOG;
        public final Locator AGREGAR_DOCUMENTO_BUTTON;
        public final Locator CREAR_DOCUMENOTS_DIALOG;
        public final Locator NOMBRE_TEXTBOX;
        public final Locator ETAPA_CONTRACTUAL_COMBOBOX;
        public final Locator TIPO_DOCUMENTO_COMBOBOX;
        public final Locator ACTIVO_BUTTON;
        public final Locator DESCRIPCION_TEXTBOX;
        public final Locator GUARDAR_BUTTON;
        public final Locator CERRAR_BUTTON;

        public ProcesosLocatorsDocumentos(Page page) {
            this.DOCUMENTOS_BUTTON = page.locator("button[name=\"frmGestion:tablaRegistros:0:j_idt43\"]");
            this.DOCUMENTOS_DIALOG = page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName("Documentos"));
            this.AGREGAR_DOCUMENTO_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" Agregar documento"));
            this.CREAR_DOCUMENOTS_DIALOG = page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName("Crear Documento"));
            this.NOMBRE_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Nombre *"));
            this.ETAPA_CONTRACTUAL_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Etapa Contractual*"));
            this.TIPO_DOCUMENTO_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Tipo Documento*"));
            this.ACTIVO_BUTTON = page.locator("[id=\"frmCreardoc:cdactivo\"]");
            this.DESCRIPCION_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Descripción"));
            this.GUARDAR_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Guardar"));
            this.CERRAR_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Cerrar"));
        }
    }

    public static class ProcesosLocatorsEstados {
        
        public final Locator ESTADOS_BUTTON;
        public final Locator ESTADOS_DIALOG;
        public final Locator CREAR_ESTADO_BUTTON;
        public final Locator CREAR_ESTADO_DIALOG;
        public final Locator TIPO_COMBOBOX;
        public final Locator NOMBRE_TEXTBOX;
        public final Locator ACTIVO_COMBOBOX;
        public final Locator MODIFICAR_FECHA_COMBOBOX;
        public final Locator MODIFICA_DATOS_COMBOBOX;
        public final Locator VALIDA_GRUPOS_COMBOBOX;
        public final Locator DESCRIPCION_TEXTBOX;
        public final Locator DOCUMENTO_COMBOBOX;
        public final Locator AGREGAR_DOCUMENTO_BUTTON;
        public final Locator GUARDAR_BUTTON;
        public final Locator CERRAR_BUTTON;
        
        public ProcesosLocatorsEstados(Page page) {
            this.ESTADOS_BUTTON = page.locator("button[name=\"frmGestion:tablaRegistros:0:j_idt44\"]");
            this.ESTADOS_DIALOG = page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName("Estados"));
            this.CREAR_ESTADO_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" Agregar estado"));
            this.CREAR_ESTADO_DIALOG = page.getByRole(AriaRole.DIALOG, new Page.GetByRoleOptions().setName("Crear Estado"));
            this.TIPO_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Tipo*"));
            this.NOMBRE_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Nombre*"));
            this.ACTIVO_COMBOBOX = page.locator("[id=\"frmCrearEstado:ceactivo\"]");
            this.MODIFICAR_FECHA_COMBOBOX = page.locator("[id=\"frmCrearEstado:cemodfecha\"]");
            this.MODIFICA_DATOS_COMBOBOX = page.locator("[id=\"frmCrearEstado:cemoddatos\"]");
            this.VALIDA_GRUPOS_COMBOBOX = page.locator("[id=\"frmCrearEstado:cevalgrupo\"]");
            this.DESCRIPCION_TEXTBOX = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Descripción*"));
            this.DOCUMENTO_COMBOBOX = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Documento"));
            this.AGREGAR_DOCUMENTO_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" Agregar documento"));
            this.GUARDAR_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Guardar"));
            this.CERRAR_BUTTON = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Cerrar"));
        }
    }
}
