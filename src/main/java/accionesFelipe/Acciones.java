package accionesFelipe;

import com.microsoft.playwright.options.AriaRole;

import databaseFelipe.Consultas;
import utilsFelipe.Utils;

public class Acciones {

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
        String nombre = databaseFelipe.Consultas.Nombre();
        Utils.llenarCampoTexto("Nombre*", nombre);

        // Llenar campo Descripción con nuevos datos
        String descripcion = databaseFelipe.Consultas.comentario();
        Utils.llenarCampoTexto("Descripcion", descripcion);

        // Hacer clic en opción "No"
        Utils.hacerClicEnElementoConLabelExacto("Editar", "No");

        // Hacer clic en botón Modificar
        Utils.hacerClicPorRole(AriaRole.BUTTON, "Modificar");
    }

    public static void verPerfil(String nombrePerfil) {
        // Implementar lógica para visualizar un perfil específico
        // Por ejemplo, buscar el perfil en la tabla y hacer clic en "Ver"
    }

    public static void eliminarPerfil(String nombrePerfil) {

        // Ordenar tabla por fecha de creación (2 clics para orden descendente)
        Utils.hacerClicEnColumnHeader("F.H. Crea: activate to sort");
        Utils.hacerClicEnColumnHeader("F.H. Crea: activate to sort");


        // Hacer clic en el botón de eliminar del primer registro (índice 0)
        Utils.hacerClicPorName("frmPerfiles:tablaRegistros:0:j_idt60");

        // Confirmar eliminación haciendo clic en "Sí"
        Utils.hacerClicEnBotonConfirmacionPorId("frmPerfiles:j_idt62");

    }

    public static void buscarPerfil(String nombrePerfil) {
        // Implementar lógica de búsqueda
        Utils.llenarCampoTexto("Buscar", nombrePerfil);
    }

    public static void editarRol(){
        // Ordenar tabla por fecha de creación (2 clics para orden descendente)
        Utils.hacerClicEnColumnHeader("F.H. Crea: activate to sort");
        Utils.hacerClicEnColumnHeader("F.H. Crea: activate to sort");

        // Hacer clic en el botón de editar del primer registro de roles
        Utils.hacerClicPorName("frmRols:tablaRegistros:0:j_idt66");

        // Llenar campo Nombre con nuevos datos
        String nombre = databaseFelipe.Consultas.Nombre();
        Utils.llenarCampoTexto("Nombre*", nombre);

        // Llenar campo Descripción con nuevos datos
        String descripcion = databaseFelipe.Consultas.comentario();
        Utils.llenarCampoTexto("Descripción*", descripcion);

        // Hacer clic en opción "No"
        Utils.hacerClicEnElementoConLabelExacto("Editar", "No");

        // Hacer clic en botón Guardar
        Utils.hacerClicPorRole(AriaRole.BUTTON, "Modificar");
    }
    public static void eliminarRol(){
        // Ordenar tabla por fecha de creación (2 clics para orden descendente)
        Utils.hacerClicEnColumnHeader("F.H. Crea: activate to sort");
        Utils.hacerClicEnColumnHeader("F.H. Crea: activate to sort");

        Utils.hacerClicPorName("frmRols:tablaRegistros:0:j_idt68");

       Utils.hacerClicEnBotonConfirmacionPorId("frmRols:j_idt70");

    }
    public static void editarUsuario(){
        Utils.hacerClicEnColumnHeader("F.H. Crea: activate to sort");
        Utils.hacerClicEnColumnHeader("F.H. Crea: activate to sort");

      Utils.hacerClicPorName("frmUsuarios:tablaRegistros:0:j_idt85");


        // Llenar campo Nombre con nuevos datos
        String nombre = databaseFelipe.Consultas.Nombre();
        Utils.llenarCampoTexto("Nombre*", nombre);

        // Llenar campo Descripción con nuevos datos
        String documento = databaseFelipe.Consultas.numeroDocumento();
        Utils.llenarCampoTexto("Documento*", documento);

        Utils.hacerClicPorRole(AriaRole.BUTTON, "Modificar");

    }
    public static void restaurarContraseñaUsuario() {
        Utils.hacerClicEnColumnHeader("F.H. Crea: activate to sort");
        Utils.hacerClicEnColumnHeader("F.H. Crea: activate to sort");

        Utils.hacerClicPorName("frmUsuarios:tablaRegistros:0:j_idt86");

        Utils.hacerClicEnBotonConfirmacionPorId("frmUsuarios:j_idt90");

    }
    public static void borrarUsuario(){
        Utils.hacerClicEnColumnHeader("F.H. Crea: activate to sort");
        Utils.hacerClicEnColumnHeader("F.H. Crea: activate to sort");

        Utils.hacerClicPorName("frmUsuarios:tablaRegistros:0:j_idt88");

        Utils.hacerClicEnBotonConfirmacionPorId("frmUsuarios:j_idt90");

    }
}