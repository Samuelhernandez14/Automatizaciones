package accionesFelipe;

import Utils.Consultas;
import Utils.Utils;


import static Utils.Utils.page;

public class AccionesGestionItems {
    public static void gestionItem() {
        Utils.hacerClicBotonGestionItems();
        page.waitForTimeout(2000);


        Utils.seleccionarEstado();

        String comentario = Consultas.comentario();
        Utils.hacerClicEnCampoTexto("Descripción*");

        Utils.llenarCampoTexto("Descripción*",comentario);

        Utils.hacerClicEnCampoTexto("Fecha Cumplimiento*");

        page.waitForTimeout(2000);

        Utils.llenarCampoTexto("Fecha Cumplimiento*","2025-10-09");

    Utils.hacerScrollHastaModificarGestionItems();

    page.waitForTimeout(1000);

    }
}
