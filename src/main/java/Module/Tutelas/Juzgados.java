package Module.Tutelas;

import Create.CreateTutelas;
import Acciones.Delete.DeleteTutelas;
import com.microsoft.playwright.Page;
import Login.Login;
import Utils.Utils;

public class Juzgados {
    private Page page;
    private Login login;

    public Juzgados(Page page) {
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
                        CreateTutelas.crearJuzgado();
                        System.out.println("      ✓ Juzgado creado");
                        break;
                    case "borrar":
                    case "eliminar":
                        DeleteTutelas.deleteJuzgado();
                        System.out.println("      ✓ Juzgado eliminado");
                        break;
                    default:
                        System.out.println("      ⚠ Acción no reconocida: " + accion);
                }

                page.waitForTimeout(1000);
            }

            System.out.println("✅ Juzgados completado exitosamente!");

        } catch (Exception e) {
            System.err.println("      ✗ Error en Juzgados: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
}