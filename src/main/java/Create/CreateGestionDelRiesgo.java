package Create;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.*;
import com.github.javafaker.Faker;
import java.nio.file.Paths;
import java.util.Locale;
import Utils.*;

public class CreateGestionDelRiesgo {

    private Faker faker;
    private Page page;

    // Constructor para recibir la página
    public CreateGestionDelRiesgo(Page page) {
        this.page = page;
        this.faker = new Faker(new Locale("es"));
    }

    // Método público para crear una agrupación completa
    public void CrearAfiliados() {
        System.out.println("🚀 Iniciando proceso de creación de agrupación...");

        String codigo = generarCodigo();
        String descripcion = "DESCRIPCION - " + faker.lorem().sentence();
        String usuarioLider = "ana maria ARENAS GIRALDO";
        String ipsCode = "786";

        try {
            // 1. Iniciar creación
            clickAndWait(AriaRole.BUTTON, "Crear");
            System.out.println("✅ Paso 1: Iniciando creación");

            // 2. Llenar código
            fillTextboxById("frmCrear:codigo", codigo);
            System.out.println("✅ Paso 2: Código ingresado - " + codigo);

            // 3. Configurar estado activo - Seleccionar NO
            clickByText("frmCrear:blActivo", "No");
            System.out.println("✅ Paso 3: Estado establecido como No");

            // 4. Seleccionar agrupamiento
            selectDropdownById("frmCrear:maAgrupado_label", "Auditiva");
            System.out.println("✅ Paso 4: Agrupamiento seleccionado - Auditiva");

            // 5. Llenar descripción
            fillTextboxById("frmCrear:descripcion", descripcion);
            System.out.println("✅ Paso 5: Descripción ingresada");

            // 6. Seleccionar categoría
            selectDropdownById("frmCrear:creaCategoria_label", "Programa Especial");
            System.out.println("✅ Paso 6: Categoría seleccionada - Programa Especial");

            // 7. Seleccionar tipo
            selectDropdownById("frmCrear:tipo_label", "Acceso");
            System.out.println("✅ Paso 7: Tipo seleccionado - Acceso");

            // 8. Agregar líder programa
            clickAndWait(AriaRole.BUTTON, "Agregar Líder Programa");
            fillAndSearch("frmUsuariosLista:tablaRegistrosUsuarios:j_idt643", usuarioLider);
            clickByLabel("Consultar Usuarios", AriaRole.BUTTON, "Refrescar");
            clickByRole(AriaRole.GRIDCELL, usuarioLider);
            System.out.println("✅ Paso 8: Líder programa agregado - " + usuarioLider);

            // 9. Configurar marca automática
            selectDropdownById("frmCrear:blMarcaAuto_label", "Sugerido");
            System.out.println("✅ Paso 9: Marca automática establecida - Sugerido");

            // 10. Configurar sexo aplica
            selectDropdownById("frmCrear:slsexoaplica_label", "Femenino");
            System.out.println("✅ Paso 10: Sexo establecido - Femenino");

            // 11. Configurar cantidad de registro
            selectDropdownById("frmCrear:slcantidadregistro_label", "Un registro");
            System.out.println("✅ Paso 11: Cantidad de registro - Un registro");

            // 12. Configurar aplicación de rescate - NO
            clickByText("frmCrear:blAplicaRescate", "No");
            System.out.println("✅ Paso 12: Aplicación rescate - No");

            // 13. Configurar direccionamiento - NO
            clickByText("frmCrear:blDirecciona", "No");
            System.out.println("✅ Paso 13: Direccionamiento - No");

            // 14. Click en j_idt270 span
            page.locator("[id=\"frmCrear:j_idt270\"] span").first().click();
            System.out.println("✅ Paso 14: j_idt270 clickeado");

            // 15. Configurar j_idt272 - NO
            clickByText("frmCrear:j_idt272", "No");
            System.out.println("✅ Paso 15: j_idt272 - No");

            // 16. Agregar IPS
            clickAndWait(AriaRole.BUTTON, "Agregar Ips");
            fillAndSearch("frmIpsLista:tablaRegistrosIps:j_idt610", ipsCode);
            clickByLabel("Consultar Ips", AriaRole.BUTTON, "Refrescar");
            clickByRole(AriaRole.GRIDCELL, ipsCode);
            System.out.println("✅ Paso 16: IPS agregada - " + ipsCode);

            // 17. Seleccionar fechas
            selectDateById("frmCrearIps:fechaInicio_input", "2");
            selectDateById("frmCrearIps:fechaFin_input", "31");
            System.out.println("✅ Paso 17: Fechas configuradas");

            // 18. Agregar (en el modal de IPS)
            clickAndWait(AriaRole.BUTTON, "Agregar");
            System.out.println("✅ Paso 18: IPS confirmada");

            // 19. Guardar
            clickAndWait(AriaRole.BUTTON, "Guardar");
            System.out.println("✅ Paso 19: Agrupación guardada");

            // 20. Validar mensaje de éxito
            page.getByText("Se creo un registro de manera").click();
            System.out.println("✅ Paso 20: Mensaje de éxito validado");

            System.out.println("✨ Proceso completado - Agrupación creada exitosamente");

        } catch (Exception e) {
            System.err.println("❌ Error durante la creación de agrupación: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    // ================== MÉTODOS AUXILIARES ==================

    private void clickAndWait(AriaRole role, String name) {
        page.getByRole(role, new Page.GetByRoleOptions().setName(name)).waitFor();
        page.getByRole(role, new Page.GetByRoleOptions().setName(name)).click();
    }

    private void clickByRole(AriaRole role, String name) {
        page.getByRole(role, new Page.GetByRoleOptions().setName(name)).waitFor();
        page.getByRole(role, new Page.GetByRoleOptions().setName(name)).click();
    }

    private void clickByLabel(String label, AriaRole role, String name) {
        page.getByLabel(label).getByRole(role, new Locator.GetByRoleOptions().setName(name)).waitFor();
        page.getByLabel(label).getByRole(role, new Locator.GetByRoleOptions().setName(name)).click();
    }

    private void clickByText(String elementId, String text) {
        page.locator("[id=\"" + elementId + "\"]").getByText(text).click();
    }

    private void fillTextboxById(String elementId, String text) {
        page.locator("[id=\"" + elementId + "\"]").click();
        page.locator("[id=\"" + elementId + "\"]").fill(text);
    }

    private void fillAndSearch(String locatorId, String value) {
        page.locator("[id=\"" + locatorId + "\"]").click();
        page.locator("[id=\"" + locatorId + "\"]").fill(value);
    }

    private void selectDropdownById(String elementId, String option) {
        page.locator("[id=\"" + elementId + "\"]").click();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(option)).waitFor();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(option)).click();
    }

    private void selectDateById(String elementId, String dayNumber) {
        page.locator("[id=\"" + elementId + "\"]").click();
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(dayNumber)).waitFor();
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(dayNumber)).click();
    }

    // ================== GENERADORES DE DATOS ==================

    private String generarCodigo() {
        return String.valueOf(faker.number().numberBetween(10000000, 99999999));
    }
}