package crearFelipe;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import databaseFelipe.Consultas;
import utilsFelipe.Utils;


import static utilsFelipe.Utils.page;

public class crearPersonal {
    public static void crearNuevoPersonal(){
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Crear")).click();

        Utils.seleccionarTipoDocumentoDinamico();

        String documento= databaseFelipe.Consultas.numeroDocumento();
        Utils.hacerClicEnCampoTexto("Documento*");

        Utils.llenarCampoTexto("Documento*",documento);

        String nombre= databaseFelipe.Consultas.nombres();
        Utils.hacerClicEnCampoTexto("Primer Nombre*");

        Utils.llenarCampoTexto("Primer Nombre*",nombre);

        String apellido = databaseFelipe.Consultas.apellidos();
        Utils.hacerClicEnCampoTexto("Primer Apellido*");

            Utils.llenarCampoTexto("Primer Apellido*",apellido);

            Utils.TipoPersonal();

        page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Cargo*")).click();

            Utils.seleccionarCargo();

            String codigo = databaseFelipe.Consultas.codigoContrato();
            Utils.hacerClicEnCampoTexto("Número Tarjeta Profesional*");

            Utils.llenarCampoTexto("Número Tarjeta Profesional*",codigo);

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Guardar")).click();


    }
}
