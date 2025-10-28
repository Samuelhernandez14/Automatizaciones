package Module.Tutelas;

import Acciones.Gestionar.GestionarTutelas;
import com.microsoft.playwright.Page;
import Login.Login;
import Utils.Utils;

public class GestionItem {
    private Page page;
    private Login login;

    public GestionItem(Page page) {
        this.page = page;
        this.login = new Login(page);
        Utils.page = page;
    }

    public void ejecutar(java.util.List<String> acciones) {
        try {
            Utils.page = this.page;

            for (String accion : acciones) {
                System.out.println("    • Ejecutando: " + accion);

                switch (accion) {  // ← Sin toLowerCase() para coincidir exactamente
                    case "GestionItem":  // ← Coincide con la configuración
                        GestionarTutelas.gestionItem();
                        System.out.println("      ✓ Gestion item completado");
                        break;
                    default:
                        System.out.println("      ⚠ Acción no reconocida: " + accion);
                }

                page.waitForTimeout(1000);
            }

            System.out.println("✅ Gestión Item completado exitosamente!");

        } catch (Exception e) {
            System.err.println("      ✗ Error en Gestión Item: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
}