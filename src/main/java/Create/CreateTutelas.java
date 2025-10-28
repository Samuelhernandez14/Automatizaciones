package Create;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;
import Utils.Utils;
import Utils.Consultas;

import static Utils.Utils.page;

public class CreateTutelas {
    public static void crearTutela() {
        Utils.hacerClicPorRole(AriaRole.BUTTON, " Crear");

        // Hacer clic en el combobox
        page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Tipo Documento*")).click();

// Seleccionar la opción "Cedula Ciudadania"
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Cedula Ciudadania")).click();


        Utils.llenarCampoTexto("Documento*", "1000896266");


        Utils.hacerClicEnCampoTexto("Nombres*");

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Agregar Contacto")).click();

        String numero = Consultas.Celular();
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

    public static void crearJuzgado(){
        Utils.hacerClicPorRole(AriaRole.BUTTON, " Crear");

        String nombres= Consultas.nombres();
        Utils.hacerClicEnCampoTexto("Nombre juzgado*");

        Utils.llenarCampoTexto("Nombre juzgado*",nombres);



        String codigo= Consultas.codigoContrato();
        Utils.hacerClicEnCampoTexto("Codigo despacho*");

        Utils.llenarCampoTexto("Codigo despacho*",codigo);

        // Hacer clic en el combobox para enfocarlo
        page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Municipio despacho*")).click();

// Escribir "m" simulando tipeo real (no fill, usa type)
        page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Municipio despacho*"))
                .type("m");

// Esperar a que aparezcan las opciones del dropdown (ajusta el selector según tu estructura HTML)
        page.waitForSelector("[role='option'], li:has-text('ANTIOQUIA')",
                new Page.WaitForSelectorOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(10000));

// Ahora hacer clic en la opción que desees
        page.locator("text=MEDELLÍN - ANTIOQUIA -").click();


        Utils.hacerClicPorRole(AriaRole.BUTTON, " Agregar Contacto");


        Utils.seleccionarTipo();

        String celular= Consultas.Celular();
        Utils.hacerClicEnCampoTexto("Contacto*");

        Utils.llenarCampoTexto("Contacto*",celular);

        Utils.hacerClicPorRole(AriaRole.BUTTON, " Adicionar");

        Utils.hacerClicPorRole(AriaRole.BUTTON, " Guardar");

    }

    public static void crearPersonal(){
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Crear")).click();

        Utils.seleccionarTipoDocumentoDinamico();

        String documento= Consultas.numeroDocumento();
        Utils.hacerClicEnCampoTexto("Documento*");

        Utils.llenarCampoTexto("Documento*",documento);

        String nombre= Consultas.nombres();
        Utils.hacerClicEnCampoTexto("Primer Nombre*");

        Utils.llenarCampoTexto("Primer Nombre*",nombre);

        String apellido = Consultas.apellidos();
        Utils.hacerClicEnCampoTexto("Primer Apellido*");

        Utils.llenarCampoTexto("Primer Apellido*",apellido);

        Utils.TipoPersonal();

        page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Cargo*")).click();

        Utils.seleccionarCargo();

        String codigo = Consultas.codigoContrato();
        Utils.hacerClicEnCampoTexto("Número Tarjeta Profesional*");

        Utils.llenarCampoTexto("Número Tarjeta Profesional*",codigo);

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Guardar")).click();


    }

    public static void crearRepresentante(){
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Crear")).click();

        String nombres= Consultas.nombres();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Nombres*")).click();

        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Nombres*")).fill(nombres);

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Guardar")).click();

    }
}
