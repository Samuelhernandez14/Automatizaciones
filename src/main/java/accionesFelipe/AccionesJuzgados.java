package accionesFelipe;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import databaseFelipe.Consultas;
import utilsFelipe.Utils;


import static utilsFelipe.Utils.page;

public class AccionesJuzgados {
    public static void editarJuzgados(){

        page.locator("#frmPersonas\\:tablaRegistros_paginator_top")
                .getByRole(AriaRole.LINK, new Locator.GetByRoleOptions().setName("Última página"))
                .click();

        Utils.hacerClicPorSelector("[id=\"frmPersonas:tablaRegistros:2241:j_idt45\"]");

        page.waitForTimeout(2000);

        String nombres= databaseFelipe.Consultas.nombres();
        Utils.hacerClicEnCampoTexto("Nombre juzgado*");

        Utils.llenarCampoTexto("Nombre juzgado*",nombres);

        String codigo= databaseFelipe.Consultas.codigoContrato();
        Utils.hacerClicEnCampoTexto("Codigo despacho*");

        Utils.llenarCampoTexto("Codigo despacho*",codigo);

       Utils.seleccionarEstadoActivo();

        Utils.hacerClicPorRole(AriaRole.BUTTON, "Modificar");
    }

    public static void borrarJuzgados(){
        Utils.hacerClicBotonEliminar();

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Si"))
                .last()
                .click();
    }
    }

