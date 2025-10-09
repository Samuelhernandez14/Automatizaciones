package Acciones.Ver;

import com.github.javafaker.Faker;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

import java.util.Locale;


public class VerAfiliados {

    private Page page;
    private Faker faker;

    public VerAfiliados (Page page) {
        this.page = page;
        this.faker = new Faker(new Locale("es"));

    }

    public void afiliados (){
        page.locator("[id=\"frmGestion:tablaRegistros:j_idt63\"]").click();
        page.locator("[id=\"frmGestion:tablaRegistros:j_idt63\"]").fill("43263067");
        page.locator("[id=\"frmGestion:tablaRegistros:j_idt63\"]").press("Tab");
        page.locator("button[name=\"frmGestion:tablaRegistros:0:j_idt45\"]").click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Salir").setExact(true)).click();

    }

}
