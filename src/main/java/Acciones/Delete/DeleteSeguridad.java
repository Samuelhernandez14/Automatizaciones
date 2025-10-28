package Acciones.Delete;

import Utils.Utils;

public class DeleteSeguridad {
    public static void deleteUsuario(){
        Utils.hacerClicEnColumnHeader("F.H. Crea: activate to sort");
        Utils.hacerClicEnColumnHeader("F.H. Crea: activate to sort");

        Utils.hacerClicPorName("frmUsuarios:tablaRegistros:0:j_idt88");

        Utils.hacerClicEnBotonConfirmacionPorId("frmUsuarios:j_idt90");

    }

    public static void deleteRol(){
        // Ordenar tabla por fecha de creación (2 clics para orden descendente)
        Utils.hacerClicEnColumnHeader("F.H. Crea: activate to sort");
        Utils.hacerClicEnColumnHeader("F.H. Crea: activate to sort");

        Utils.hacerClicPorName("frmRols:tablaRegistros:0:j_idt68");

        Utils.hacerClicEnBotonConfirmacionPorId("frmRols:j_idt70");

    }

    public static void deletePerfil(String nombrePerfil) {

        // Ordenar tabla por fecha de creación (2 clics para orden descendente)
        Utils.hacerClicEnColumnHeader("F.H. Crea: activate to sort");
        Utils.hacerClicEnColumnHeader("F.H. Crea: activate to sort");


        // Hacer clic en el botón de eliminar del primer registro (índice 0)
        Utils.hacerClicPorName("frmPerfiles:tablaRegistros:0:j_idt60");

        // Confirmar eliminación haciendo clic en "Sí"
        Utils.hacerClicEnBotonConfirmacionPorId("frmPerfiles:j_idt62");

    }

}
