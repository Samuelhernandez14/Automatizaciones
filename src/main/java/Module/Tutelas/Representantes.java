package Module.Tutelas;

import Create.CreateTutelas;
import com.microsoft.playwright.Page;
import Login.Login;
import Utils.Utils;
import Acciones.Edit.EditTutelas;

public class Representantes {
    private Page page;
    private Login login;

    public Representantes(Page page) {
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
                        CreateTutelas.crearRepresentante();
                        System.out.println("      ✓ Representante creado");
                        break;
                    case "editar":
                         EditTutelas.editarRepresetante();
                        System.out.println("      ✓ Representante editado");
                        break;
                    default:
                        System.out.println("      ⚠ Acción no reconocida: " + accion);
                }

                page.waitForTimeout(1000);
            }

            System.out.println("✅ Representantes completado exitosamente!");

        } catch (Exception e) {
            System.err.println("      ✗ Error en Representantes: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
}