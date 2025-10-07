package Acciones.Gestionar;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.*;
import com.microsoft.playwright.Locator;
import java.nio.file.Paths;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.*;

public class GestionarAnticipos {

    private Page page;

    // Constructor para recibir la página
    public GestionarAnticipos(Page page) {
        this.page = page;
    }

    // Metodo público para ser llamado desde la clase principal
    public void GestionarAnticipoCompleto() {
        System.out.println("🔄 Iniciando proceso de creación de anticipo...");

        try {
            // 1. Iniciar creación
            page.locator("[id=\"frmAnticipos:tablaRegistros:0:j_idt51\"]").click();
            clickAndWait(AriaRole.BUTTON, "Agregar Item");
            clickAndWait(AriaRole.BUTTON, "Agregar Procedimiento");
            System.out.println("✅ Proceso iniciado correctamente");

            // 2. Configurar tecnología
            page.locator("[id=\"frmTecnologiaBusqueda:tablaRegistrosTecnologias:j_idt1533\"]").click();
            page.locator("[id=\"frmTecnologiaBusqueda:tablaRegistrosTecnologias:j_idt1533\"]").press("CapsLock");
            page.locator("[id=\"frmTecnologiaBusqueda:tablaRegistrosTecnologias:j_idt1533\"]").fill("T34001");
            page.getByLabel("Consultar Tecnologia").getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Refrescar")).click();
            page.getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName("T34001 TRANSPORTE NO ASISTENCIAL MONTEBELLO - CALDAS (IDA Y REGRESO) (CUPS -")).getByRole(AriaRole.GRIDCELL).first().click();
            System.out.println("✅ Tecnología configurada correctamente");

            // 3. Configurar medicamento
            clickAndWait(AriaRole.BUTTON, "Agregar Medicamento");
            page.locator("[id=\"frmMedicamentoBusqueda:tablaRegistrosMedicamentos:j_idt1552\"]").click();
            page.locator("[id=\"frmMedicamentoBusqueda:tablaRegistrosMedicamentos:j_idt1552\"]").fill("10158");
            page.getByLabel("Consultar Medicamento").getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Refrescar")).click();
            clickAndWait(AriaRole.GRIDCELL, "10158");
            System.out.println("✅ Medicamento configurado correctamente");

            // 4. Configurar valores
            fillTextbox("Valor Tecnología*", "$983,808");
            clickAndWait(AriaRole.BUTTON, "Guardar");
            clickAndWait(AriaRole.GRIDCELL, "10158");
            System.out.println("✅ Valores configurados y guardados");

            // 5. Agregar gestiones
            clickAndWait(AriaRole.BUTTON, "Agregar Gestiones");
            page.locator("[id=\"frmGestionObservacion:j_idt1109\"]").click();
            page.locator("[id=\"frmGestionObservacion:j_idt1109\"]").fill("OBSERVACION");
            clickAndWait(AriaRole.BUTTON, "Guardar");
            System.out.println("✅ Gestiones agregadas correctamente");

            // 6. Agregar adjunto
            clickAndWait(AriaRole.BUTTON, "Agregar Adjunto");
            selectDropdown("[id=\"frmAdjunto:somTipo\"] span", 1, "Historia Clínica");
            page.getByLabel("Archivo", new Page.GetByLabelOptions().setExact(true)).getByText("Archivo").click();
            page.getByLabel("Archivo", new Page.GetByLabelOptions().setExact(true)).setInputFiles(Paths.get("EXAMENES MEDICOS - SAMUEL  HERNANDEZ BOLIVAR.pdf"));
            fillTextbox("Valor Cotizado*", "$983,808");
            System.out.println("✅ Adjunto agregado correctamente");

            // 7. Finalizar gestión
            page.getByLabel("Gestionar").getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Gestionar")).click();
            page.getByText("La cotización es exitosamente").waitFor();
            assertThat(page.getByText("La cotización es exitosamente")).isVisible();
            System.out.println("✅ Validación exitosa - Anticipo gestionado correctamente");

        } catch (Exception e) {
            System.err.println("❌ Error durante la gestión: " + e.getMessage());
            throw e;
        }
    }

    // Método parametrizado para gestionar anticipo con datos dinámicos
    public void gestionarAnticipoParametrizado(String codigoTecnologia, String codigoMedicamento,
                                               String valorTecnologia, String observacion,
                                               String rutaArchivo, String valorCotizado) {
        System.out.println("🔄 Iniciando proceso parametrizado de gestión de anticipo...");

        try {
            // 1. Iniciar creación
            page.locator("[id=\"frmAnticipos:tablaRegistros:0:j_idt51\"]").click();
            clickAndWait(AriaRole.BUTTON, "Agregar Item");
            clickAndWait(AriaRole.BUTTON, "Agregar Procedimiento");
            System.out.println("✅ Proceso iniciado correctamente");

            // 2. Configurar tecnología
            page.locator("[id=\"frmTecnologiaBusqueda:tablaRegistrosTecnologias:j_idt1533\"]").click();
            page.locator("[id=\"frmTecnologiaBusqueda:tablaRegistrosTecnologias:j_idt1533\"]").press("CapsLock");
            page.locator("[id=\"frmTecnologiaBusqueda:tablaRegistrosTecnologias:j_idt1533\"]").fill(codigoTecnologia);
            page.getByLabel("Consultar Tecnologia").getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Refrescar")).click();
            page.getByRole(AriaRole.ROW, new Page.GetByRoleOptions().setName(codigoTecnologia + " TRANSPORTE NO ASISTENCIAL MONTEBELLO - CALDAS (IDA Y REGRESO) (CUPS -")).getByRole(AriaRole.GRIDCELL).first().click();
            System.out.println("✅ Tecnología " + codigoTecnologia + " configurada correctamente");

            // 3. Configurar medicamento
            clickAndWait(AriaRole.BUTTON, "Agregar Medicamento");
            page.locator("[id=\"frmMedicamentoBusqueda:tablaRegistrosMedicamentos:j_idt1552\"]").click();
            page.locator("[id=\"frmMedicamentoBusqueda:tablaRegistrosMedicamentos:j_idt1552\"]").fill(codigoMedicamento);
            page.getByLabel("Consultar Medicamento").getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Refrescar")).click();
            clickAndWait(AriaRole.GRIDCELL, codigoMedicamento);
            System.out.println("✅ Medicamento " + codigoMedicamento + " configurado correctamente");

            // 4. Configurar valores
            fillTextbox("Valor Tecnología*", valorTecnologia);
            clickAndWait(AriaRole.BUTTON, "Guardar");
            clickAndWait(AriaRole.GRIDCELL, codigoMedicamento);
            System.out.println("✅ Valores configurados y guardados");

            // 5. Agregar gestiones
            clickAndWait(AriaRole.BUTTON, "Agregar Gestiones");
            page.locator("[id=\"frmGestionObservacion:j_idt1109\"]").click();
            page.locator("[id=\"frmGestionObservacion:j_idt1109\"]").fill(observacion);
            clickAndWait(AriaRole.BUTTON, "Guardar");
            System.out.println("✅ Gestiones agregadas correctamente");

            // 6. Agregar adjunto
            clickAndWait(AriaRole.BUTTON, "Agregar Adjunto");
            selectDropdown("[id=\"frmAdjunto:somTipo\"] span", 1, "Historia Clínica");
            page.getByLabel("Archivo", new Page.GetByLabelOptions().setExact(true)).getByText("Archivo").click();
            page.getByLabel("Archivo", new Page.GetByLabelOptions().setExact(true)).setInputFiles(Paths.get(rutaArchivo));
            fillTextbox("Valor Cotizado*", valorCotizado);
            System.out.println("✅ Adjunto agregado correctamente");

            // 7. Finalizar gestión
            page.getByLabel("Gestionar").getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Gestionar")).click();
            page.getByText("La cotización es exitosamente").waitFor();
            assertThat(page.getByText("La cotización es exitosamente")).isVisible();
            System.out.println("✅ Validación exitosa - Anticipo gestionado correctamente");

        } catch (Exception e) {
            System.err.println("❌ Error durante la gestión parametrizada: " + e.getMessage());
            throw e;
        }
    }

    // ================== MÉTODOS AUXILIARES ==================

    private void clickAndWait(AriaRole role, String name) {
        page.getByRole(role, new Page.GetByRoleOptions().setName(name)).waitFor();
        page.getByRole(role, new Page.GetByRoleOptions().setName(name)).click();
    }

    private void selectDropdown(String selector, int index, String option) {
        page.locator(selector).nth(index).waitFor();
        page.locator(selector).nth(index).click();

        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(option)).waitFor();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(option)).click();
    }

    private void selectCombobox(String placeholder, String option) {
        page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName(placeholder)).waitFor();
        page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName(placeholder)).click();

        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(option)).waitFor();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(option)).click();
    }

    private void fillTextbox(String placeholder, String text) {
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName(placeholder)).waitFor();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName(placeholder)).fill(text);
    }
}

// ================== EJEMPLO DE USO ==================
/*
// Para usar desde tu clase principal:

GestionarAnticipos gestionar = new GestionarAnticipos(page);

// Método original sin parámetros:
gestionar.GestionarAnticipoCompleto();

// Método con parámetros personalizados:
gestionar.gestionarAnticipoParametrizado(
    "T34001",                                    // código tecnología
    "10158",                                     // código medicamento  
    "$983,808",                                  // valor tecnología
    "OBSERVACION PERSONALIZADA",                 // observación
    "MI_ARCHIVO_PERSONALIZADO.pdf",             // ruta archivo
    "$983,808"                                   // valor cotizado
);
*/