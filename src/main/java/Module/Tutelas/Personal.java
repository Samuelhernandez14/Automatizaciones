package Module.Tutelas;

import Create.CreateTutelas;
import Acciones.Delete.DeleteTutelas;
import com.microsoft.playwright.Page;
import Login.Login;
import Utils.Utils;

public class Personal {
    private Page page;
    private Login login;

    public Personal(Page page) {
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
                        CreateTutelas.crearPersonal();
                        System.out.println("      ✓ Personal creado");
                        break;
                    case "borrar":
                    case "eliminar":
                        DeleteTutelas.deletePersonal();
                        System.out.println("      ✓ Personal eliminado");
                        break;
                    default:
                        System.out.println("      ⚠ Acción no reconocida: " + accion);
                }

                page.waitForTimeout(1000);
            }

            System.out.println("✅ Personal completado exitosamente!");

        } catch (Exception e) {
            System.err.println("      ✗ Error en Personal: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
}