package Acciones.Ver;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class verAutorizaciones {
    private Page page;

    // Constructor para recibir la página
    public verAutorizaciones(Page page) {
        this.page = page;
    }

    public void ver () {
        page.locator("[id=\"frmAnticipos:tablaRegistros:0:j_idt50\"]").click();
        fillTextbox("Observacion clase","Observacion clase u34009834*");
        page.locator("[id=\"frmEditar:gerente\"] span").nth(1).click();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("LUISA FERNANDA ROJAS VILLADA")).click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Modificar")).click();
        page.locator("[id=\"frmSelEmpBoton:mensajeGeneral_container\"] span").first().click();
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
        page.getByText(placeholder).click();
        page.getByText(placeholder).fill(text);
    }

}

