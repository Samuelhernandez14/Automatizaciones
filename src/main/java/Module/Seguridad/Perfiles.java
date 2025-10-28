package Module.Seguridad;

import Create.CreateSeguridad;
import Acciones.Delete.DeleteSeguridad;
import Acciones.Edit.EditSeguridad;
import com.microsoft.playwright.Page;
import Login.Login;
import Utils.Utils;
import FiltrosBusquedad.FiltroSeguridad;
public class Perfiles {
    private Page page;
    private Login login;

    public Perfiles(Page page) {
        this.page = page;
        this.login = new Login(page);
        Utils.page = page;  // ← ESTO ESTÁ
    }

    public void ejecutar(java.util.List<String> acciones) {
        try {
            Utils.page = this.page;

            for (String accion : acciones) {
                System.out.println("    • Ejecutando: " + accion);

                switch (accion.toLowerCase()) {
                    case "crear":
                        CreateSeguridad.crearPerfilCompleto();
                        System.out.println("      ✓ Perfil creado");
                        break;
                    case "editar":
                        EditSeguridad.editarPerfil();
                        System.out.println("      ✓ Perfil editado");
                        break;
                    case "eliminar":
                        DeleteSeguridad.deletePerfil("");
                        System.out.println("      ✓ Perfil eliminado");
                        break;
                    case "buscar":
                        FiltroSeguridad.buscarPerfil();
                        System.out.println("      ✓ Perfil eliminado");
                        break;
                    default:
                        System.out.println("      ⚠ Acción no reconocida: " + accion);
                }

                page.waitForTimeout(1000);
            }

            System.out.println("✅ Perfiles completado exitosamente!");

        } catch (Exception e) {
            System.err.println("      ✗ Error en Perfiles: " + e.getMessage());
            throw e;
        }
    }
}