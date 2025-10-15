package accionesFelipe;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import databaseFelipe.Consultas;
import utilsFelipe.Utils;


import static utilsFelipe.Utils.page;

public class AccionesTutelas {

    public static void editarTutela() {


        Utils.hacerClicPorSelector("button[name=\"frmTutelas:tablaRegistros:0:j_idt50\"]");

        Utils.hacerClicPorRole(AriaRole.BUTTON, "Editar Estado");

        // Esperar que el modal cargue
        page.waitForTimeout(3000);





        Utils.seleccionarProceso();


        // Esperar que aparezcan las opciones
        page.waitForTimeout(5000);


      Utils.hacerScrollHastaModificar();

        Utils.hacerClicPorRole(AriaRole.BUTTON, "Modificar");

        page.waitForTimeout(5000);



    }

    public static void gestionar(){
        Utils.hacerClicPorSelector("button[name=\"frmTutelas:tablaRegistros:0:j_idt51\"]");

        Utils.hacerClicPorRole(AriaRole.BUTTON, "Gestionar Estado");

        Utils.hacerClicPorRole(AriaRole.BUTTON, "Generar Poder");

        page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Apoderado*")).click();

        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("FELIPE BEDOYA")).click();

        Utils.seleccionarAbogado();

        Utils.hacerClicPorRole(AriaRole.BUTTON, "Descargar Documento");


    }
    public static void gestionarEstado(){
        Utils.hacerClicPorSelector("button[name=\"frmTutelas:tablaRegistros:0:j_idt51\"]");

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Gestionar Estado"))
                .first()  // Toma el primer botón
                .click();

        Utils.hacerClicPorRole(AriaRole.BUTTON, "Agregar Procedimiento");

        //sirve para prestadores etc
        Utils.seleccionarTecnologiaAleatoria();

      Utils.tipoPrestracion();

      Utils.tipoServicio();

      Utils.causa();

      Utils.presentacion();


      Utils.hacerClicEnCampoTexto("Fecha Envio");

      Utils.llenarCampoTexto("Fecha Envio","2025-09-07");

      Utils.hacerClicEnCampoTexto("Fecha Orden Medica*");

      Utils.llenarCampoTexto("Fecha Orden Medica*","2025-10-01");


        Utils.hacerClicEnCampoTexto("Cantidad*");

        Utils.llenarCampoTexto("Cantidad*","3");


        Utils.hacerClicEnBotonConfirmacionPorId("frmCrearItemAdicional:j_idt764");


        Utils.Prescripción();


        String descripcion= databaseFelipe.Consultas.comentario();
        Utils.hacerClicEnCampoTexto("Descripción*");

        Utils.llenarCampoTexto("Descripción*",descripcion);


        page.waitForTimeout(1000);
        Utils.hacerClicEnBotonConfirmacionPorId("frmCrearItemAdicional:aplicaAsignacion");

        Utils.seleccionarTipoAsig();

        page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Estado de Solicitud")).click();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("En gestion")).click();

        Utils.UsuarioAsignado();

        Utils.hacerClicPorRole(AriaRole.BUTTON, "Agregar Diagnostico");

        Utils.diagnostico();

        Utils.hacerClicEnBotonConfirmacionPorId("frmCrearDiagnostico:j_idt1686");

        Utils.hacerScrollHastaAdicionar();

        Utils.hacerClicEnBotonConfirmacionPorId("frmCrearTablaItem:j_idt658");

        Utils.hacerClicPorRole(AriaRole.BUTTON, "Guardar");


        page.waitForTimeout(5000);
    }



    public static void gestionarAgregarEstado() {
        Page page = Utils.obtenerPagina();

        Utils.hacerClicPorSelector("button[name=\"frmTutelas:tablaRegistros:0:j_idt51\"]");

        Utils.hacerClicPorRole(AriaRole.BUTTON, "Agregar Estado");

        Utils.proceso();

        Utils.estado();

        Utils.hacerClicEnCampoTexto("Fecha Notificación*");

        Utils.llenarCampoTexto("Fecha Notificación*", "2025-09-30");

        Utils.hacerClicEnCampoTexto("Fecha Vencimiento*");

        Utils.llenarCampoTexto("Fecha Vencimiento*", "2025-10-30");

        Utils.hacerClicPorRole(AriaRole.BUTTON, "Adicionar");

        page.waitForTimeout(7000);

        Utils.hacerClicPorRole(AriaRole.BUTTON, "Guardar");

        page.waitForTimeout(7000);
    }

    public static void editarResponsable(){
        Utils.hacerClicBotonAgregarAleatorio();

        Utils.seleccionarResponsable();

        Utils.hacerClicPorRole(AriaRole.BUTTON, "Modificar");
    }

    public static void borrarTutela(){
    Utils.hacerClicBotonEliminarAleatorio();

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Si"))
                .last()
                .click();
    }
}
