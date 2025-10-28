package Module.Seguridad;

import Create.CreateSeguridad;
import Acciones.Delete.DeleteSeguridad;
import Acciones.Edit.EditSeguridad;
import Acciones.restaurarContraseña.restaurarContraseñaUsuario;
import com.microsoft.playwright.Page;
import Login.Login;
import Utils.Utils;

public class Usuarios {
    private Page page;
    private Login login;

    public Usuarios(Page page) {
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
                        CreateSeguridad.crearUsuario();
                        System.out.println("      ✓ Usuario creado");
                        break;
                    case "editar":
                        EditSeguridad.editarUsuario();
                        System.out.println("      ✓ Usuario editado");
                        break;

                    case "borrar":
                        DeleteSeguridad.deleteUsuario();
                        System.out.println("      ✓ Usuario eliminado");
                        break;

                    case "restaurar contraseña":
                        restaurarContraseñaUsuario.restaurarContraseñaUsuario();
                        System.out.println("      ✓ Contraseña restaurada");
                        break;
                    default:
                        System.out.println("      ⚠ Acción no reconocida: " + accion);
                }

                page.waitForTimeout(1000);
            }

            System.out.println("✅ Usuarios completado exitosamente!");

        } catch (Exception e) {
            System.err.println("      ✗ Error en Usuarios: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
}
