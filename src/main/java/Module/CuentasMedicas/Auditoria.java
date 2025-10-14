package Module.CuentasMedicas;

import Acciones.Gestionar.GestionarCuentasMedicas;
import Login.Login;
import com.microsoft.playwright.Page;

public class Auditoria {
    private Page page;
    private Login login;
    private Acciones.Gestionar.GestionarCuentasMedicas gestionar;

    public Auditoria(Page page) {
        this.page = page;
        this.login = new Login(page);
        this.gestionar = new GestionarCuentasMedicas(page);
    }

    public void ejecutar(java.util.List<String> acciones) {
        try {
            for (String accion : acciones) {
                System.out.println("    • Ejecutando: " + accion);

                switch (accion) {
                    case "Gestionar":
                        gestionar.Auditoria(page);
                        System.out.println("      ✓ Gestionar aplicados");
                        break;
                }
                page.waitForTimeout(1000);
            }
        } catch (Exception e) {
            System.err.println("      ✗ Error en Anticipos: " + e.getMessage());
        }
    }

    private void ver() {
        page.click("button:has-text('Ver')");
        page.waitForTimeout(500);
    }

    private void descargarArchivos() {
        page.click("button:has-text('Descargar')");
        page.waitForTimeout(500);
    }

    private void devolver() {
        page.click("button:has-text('Devolver')");
        page.waitForTimeout(500);
    }

    private void autorizar() {
        page.click("button:has-text('Autorizar')");
        page.waitForTimeout(500);
    }

    private void cancelar() {
        page.click("button:has-text('Cancelar')");
        page.waitForTimeout(500);
    }
}