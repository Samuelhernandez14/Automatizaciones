package Module.Seguridad;

import Create.CreateSeguridad;
import Acciones.Delete.DeleteSeguridad;
import Acciones.Edit.EditSeguridad;
import com.microsoft.playwright.Page;
import Login.Login;
import Utils.Utils;

public class Roles {
    private Page page;
    private Login login;

    public Roles(Page page) {
        this.page = page;
        this.login = new Login(page);
        Utils.page = page;
    }

    public void ejecutar(java.util.List<String> acciones) {
        try {

            Utils.page = this.page;

            for (String accion : acciones) {
                System.out.println("    • Ejecutando: " + accion);

                switch (accion.toLowerCase()) {
                    case "crear":
                        CreateSeguridad.crearRolCompleto();
                        System.out.println("      ✓ Rol creado");
                        break;
                    case "editar":
                        EditSeguridad.editarRol();
                        System.out.println("      ✓ Rol editado");
                        break;
                    case "eliminar":
                        DeleteSeguridad.deleteRol();
                        System.out.println("      ✓ Rol eliminado");
                        break;
                    default:
                        System.out.println("      ⚠ Acción no reconocida: " + accion);
                }

                page.waitForTimeout(1000);
            }

            System.out.println("✅ Roles completado exitosamente!");

        } catch (Exception e) {
            System.err.println("      ✗ Error en Roles: " + e.getMessage());
            throw e;
        }
    }
}