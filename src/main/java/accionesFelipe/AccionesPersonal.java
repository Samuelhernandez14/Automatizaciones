package accionesFelipe;
import Utils.Consultas;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import Utils.Utils;


import static Utils.Utils.page;

public class AccionesPersonal {
    public static void editarPersonal(){
        page.locator("button[name=\"frmPersonal:tablaRegistros:0:j_idt45\"]").click();

        String documento= Consultas.numeroDocumento();
        Utils.hacerClicEnCampoTexto("Documento*");

        Utils.llenarCampoTexto("Documento*",documento);

        String nombre= Consultas.nombres();
        Utils.hacerClicEnCampoTexto("Primer Nombre*");

        Utils.llenarCampoTexto("Primer Nombre*",nombre);

        String apellido = Consultas.apellidos();
        Utils.hacerClicEnCampoTexto("Primer Apellido*");

        Utils.llenarCampoTexto("Primer Apellido*",apellido);

    }
    public static void borrarProfesional(){
        page.locator("button[name=\"frmPersonal:tablaRegistros:0:j_idt46\"]").click();

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Si").setExact(true)).click();
    }
}
