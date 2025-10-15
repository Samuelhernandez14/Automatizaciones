package crearFelipe;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;

import databaseFelipe.Consultas;
import utilsFelipe.Utils;


import static utilsFelipe.Utils.page;

public class crearNuevoJuzgado {

    public static void crearNewJuzgado(){
        Utils.hacerClicPorRole(AriaRole.BUTTON, " Crear");

        String nombres= databaseFelipe.Consultas.nombres();
        Utils.hacerClicEnCampoTexto("Nombre juzgado*");

        Utils.llenarCampoTexto("Nombre juzgado*",nombres);



        String codigo= databaseFelipe.Consultas.codigoContrato();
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

        String celular= databaseFelipe.Consultas.Celular();
        Utils.hacerClicEnCampoTexto("Contacto*");

        Utils.llenarCampoTexto("Contacto*",celular);

        Utils.hacerClicPorRole(AriaRole.BUTTON, " Adicionar");

        Utils.hacerClicPorRole(AriaRole.BUTTON, " Guardar");

    }
}
