package Acciones.Edit;

import com.microsoft.playwright.options.AriaRole;
import Utils.Utils;
import Utils.Consultas;

public class EditSeguridad {
    public static void editarRol(){
        // Ordenar tabla por fecha de creación (2 clics para orden descendente)
        Utils.hacerClicEnColumnHeader("F.H. Crea: activate to sort");
        Utils.hacerClicEnColumnHeader("F.H. Crea: activate to sort");

        // Hacer clic en el botón de editar del primer registro de roles
        Utils.hacerClicPorName("frmRols:tablaRegistros:0:j_idt66");

        // Llenar campo Nombre con nuevos datos
        String nombre = Consultas.Nombre();
        Utils.llenarCampoTexto("Nombre*", nombre);

        // Llenar campo Descripción con nuevos datos
        String descripcion = Consultas.comentario();
        Utils.llenarCampoTexto("Descripción*", descripcion);

        // Hacer clic en opción "No"
        Utils.hacerClicEnElementoConLabelExacto("Editar", "No");

        // Hacer clic en botón Guardar
        Utils.hacerClicPorRole(AriaRole.BUTTON, "Modificar");
    }

    public static void editarUsuario(){
        Utils.hacerClicEnColumnHeader("F.H. Crea: activate to sort");
        Utils.hacerClicEnColumnHeader("F.H. Crea: activate to sort");

        Utils.hacerClicPorName("frmUsuarios:tablaRegistros:0:j_idt85");


        // Llenar campo Nombre con nuevos datos
        String nombre = Consultas.Nombre();
        Utils.llenarCampoTexto("Nombre*", nombre);

        // Llenar campo Descripción con nuevos datos
        String documento = Consultas.numeroDocumento();
        Utils.llenarCampoTexto("Documento*", documento);

        Utils.hacerClicPorRole(AriaRole.BUTTON, "Modificar");

    }

    public static void editarPerfil() {
        // Aquí se implementarían las acciones para editar un perfil
        // Por ejemplo, buscar el perfil y hacer clic en editar
        // Luego modificar los campos necesarios

        // Ordenar tabla por fecha de creación (2 clics para orden descendente)
        Utils.hacerClicEnColumnHeader("F.H. Crea: activate to sort");
        Utils.hacerClicEnColumnHeader("F.H. Crea: activate to sort");

        // Hacer clic en el botón de editar del primer registro
        Utils.hacerClicPorSelector("button[name=\"frmPerfiles:tablaRegistros:0:j_idt58\"]");

        // Llenar campo Nombre con nuevos datos
        String nombre = Consultas.Nombre();
        Utils.llenarCampoTexto("Nombre*", nombre);

        // Llenar campo Descripción con nuevos datos
        String descripcion = Consultas.comentario();
        Utils.llenarCampoTexto("Descripcion", descripcion);

        // Hacer clic en opción "No"
        Utils.hacerClicEnElementoConLabelExacto("Editar", "No");

        // Hacer clic en botón Modificar
        Utils.hacerClicPorRole(AriaRole.BUTTON, "Modificar");
    }
}
