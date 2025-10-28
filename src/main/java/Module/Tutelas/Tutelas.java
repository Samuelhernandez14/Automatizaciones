package Module.Tutelas;

import Create.CreateTutelas;
import Acciones.Delete.DeleteTutelas;
import Acciones.Edit.EditTutelas;
import com.microsoft.playwright.Page;
import Login.Login;
import Utils.Utils;
import Acciones.Gestionar.GestionarTutelas;
public class Tutelas {
    private Page page;
    private Login login;

    public Tutelas(Page page) {
        this.page = page;
        this.login = new Login(page);
        // CRÍTICO: Inicializar Utils.page
        Utils.page = page;
    }

    public void ejecutar(java.util.List<String> acciones) {
        try {
            Utils.page = this.page;

            for (String accion : acciones) {
                System.out.println("    • Ejecutando: " + accion);

                switch (accion.toLowerCase()) {
                    case "crear":
                        CreateTutelas.crearTutela();
                        System.out.println("      ✓ Tutela creada");
                        break;
                    case "editar":
                        EditTutelas.editarTutela();
                        System.out.println("      ✓ Tutela editada");
                        break;
                    case "poder":
                        GestionarTutelas.gestionar();
                        System.out.println("      ✓ Poder generado");
                        break;
                    case "gestionar":
                        GestionarTutelas.gestionarEstado();
                        System.out.println("      ✓ Tutela gestionada");
                        break;
                    case "estado":
                        GestionarTutelas.gestionarAgregarEstado();
                        System.out.println("      ✓ Se Agrego Estado Tutela");
                        break;
                    case "borrar":
                    case "eliminar":
                        DeleteTutelas.deleteTutela();
                        System.out.println("      ✓ Tutela eliminada");
                        break;
                    default:
                        System.out.println("      ⚠ Acción no reconocida: " + accion);
                }

                page.waitForTimeout(1000);
            }

            System.out.println("✅ Tutelas completado exitosamente!");

        } catch (Exception e) {
            System.err.println("      ✗ Error en Tutelas: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
}