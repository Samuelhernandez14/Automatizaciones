package Create;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.*;
import com.github.javafaker.Faker;
import java.util.Locale;

public class CreateAnticipos {

    private Faker faker;
    private Page page;

    // Constructor para recibir la página
    public CreateAnticipos(Page page) {
        this.page = page;
        this.faker = new Faker(new Locale("es"));

    }

    // Metodo público para ser llamado desde la clase principal
    public void crearAnticipoCompleto() {


        try {
            // 1. Iniciar creación
            clickAndWait(AriaRole.BUTTON, "Crear");

            // 2. Configurar formulario principal
            selectDropdown("[id=\"frmCrear:tipo\"] span", 1, "Individual");
            // Seleccionar clase: Otro
            selectDropdown("[id=\"frmCrear:clase\"] div", 1, "Otro");
            //APROBADO POR
            selectDropdown("[id=\"frmCrear:aprobadoPor\"] span",1,"KENIA INES ARRIETA ARAUJO");
            // Seleccionar solicitante
            selectCombobox("Solicitante*", "ISAMAR LONDONO ECHAVARRIA");
            // Llenar observación clase
            fillTextbox("Observación Clase*", "Observacion clase");
            System.out.println("✅ Formulario principal configurado");


            // 3. Agregar afiliado
            // Click en agregar afiliado
            clickAndWait(AriaRole.BUTTON, "Agregar Afiliado");
            page.waitForTimeout(5000);
            // Seleccionar afiliado por cédula
            Utils.Utils1.establecerPagina(page);
            Utils.Utils1.seleccionarAfiliado();


            // 4. Agregar IPS
            // Click en agregar IPS
            clickAndWait(AriaRole.BUTTON, "Agregar IPS");
            // Seleccionar IPS por código
            clickAndWait(AriaRole.GRIDCELL, "050012180402");
            System.out.println("✅ IPS agregada correctamente");


            // 5. Completar justificación y guardar
            // Llenar justificación
            fillTextbox("Justificación*", "justificación");
            System.out.println("✅ Justificación completada y guardada");


            // 6. Agregar diagnóstico
            // Click en agregar diagnóstico
            clickAndWait(AriaRole.BUTTON, "Agregar Diagnostico");
            // Seleccionar diagnóstico
            clickAndWait(AriaRole.GRIDCELL, "A009");
            // Guardar final
            clickAndWait(AriaRole.BUTTON, "Guardar");
            System.out.println("✅ Diagnóstico agregado y guardado");


            // 7. Validar resultado final
            page.getByText("MENSAJE", new Page.GetByTextOptions().setExact(true)).waitFor();
            assertThat(page.getByText("MENSAJE", new Page.GetByTextOptions().setExact(true))).isVisible();
            System.out.println("✅ Validación exitosa - Mensaje confirmado");


        } catch (Exception e) {
            System.err.println("❌ Error durante la creación: " + e.getMessage());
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