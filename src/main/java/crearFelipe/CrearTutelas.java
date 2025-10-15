package crearFelipe;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import databaseFelipe.Consultas;
import utilsFelipe.Utils;


import static utilsFelipe.Utils.page;

public class CrearTutelas {
    public static void crearTutelaNueva() {
        Utils.hacerClicPorRole(AriaRole.BUTTON, " Crear");

        // Hacer clic en el combobox
        page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Tipo Documento*")).click();

// Seleccionar la opción "Cedula Ciudadania"
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Cedula Ciudadania")).click();


        Utils.llenarCampoTexto("Documento*", "1000896266");


        Utils.hacerClicEnCampoTexto("Nombres*");

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Agregar Contacto")).click();

        String numero = databaseFelipe.Consultas.Celular();
        Utils.hacerClicEnCampoTexto("Número*");

        Utils.llenarCampoTexto("Número*",numero);

        Utils.hacerClicPorRole(AriaRole.BUTTON, " Adicionar");

        Utils.hacerClicEnCampoTexto("Número Radicado*");

        Utils.llenarCampoTexto("Número Radicado*","39493204329400367896432");

        Utils.hacerScrollHastaFechaNotificación();

        page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Ubicación Juzgado*")).click();

        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("MEDELLÍN")).click();

        page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Proceso*")).click();

        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("En trámite")).click();

        page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Estado*")).click();

        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Tutela Nueva")).click();

        Utils.hacerClicEnCampoTexto("Fecha Notificación*");

        Utils.llenarCampoTexto("Fecha Notificación*", "2025-09-30");

        Utils.hacerClicEnCampoTexto("Fecha Vencimiento*");

        Utils.llenarCampoTexto("Fecha Vencimiento*", "2025-10-30");

        Utils.seleccionarMedida();

        Utils.seleccionarTipoJuzgado();

        Utils.hacerClicEnBotonConfirmacionPorId("frmCrear:j_idt279");

        page.waitForTimeout(5000);
    }

}