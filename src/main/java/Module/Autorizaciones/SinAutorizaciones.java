package Module.Autorizaciones;

import com.microsoft.playwright.Page;
import FiltrosBusquedad.FiltrosAutorizaciones;
import Create.CreateAutorizaciones;

public class SinAutorizaciones {
    private Page page;
    private FiltrosAutorizaciones filtros;
    private CreateAutorizaciones crear;

    public SinAutorizaciones(Page page) {
        this.page = page;
        this.filtros = new FiltrosAutorizaciones(page);
    }

    public void ejecutar(java.util.List<String> acciones) {
        try {
            for (String accion : acciones) {
                System.out.println("    • Ejecutando: " + accion);

                switch (accion) {
                    case "Filtros":
                        filtros.filtrosGrupos();
                        System.out.println("      ✓ Filtros aplicados");
                        break;
                    case "Ver ":
                        ver();
                        System.out.println("      ✓ Ver  ejecutado");
                        break;
                    case "Gestionar":
                        gestionar();
                        System.out.println("      ✓ Gestionar ejecutado");
                        break;
                    case "Ver Solicitud":
                        versolicitud();
                        System.out.println("      ✓ Ver Solicitud ejecutado");
                        break;
                }
                page.waitForTimeout(1000);
            }
        } catch (Exception e) {
            System.err.println("      ✗ Error en Solicitudes: " + e.getMessage());
        }

    }

    private void gestionar() {
        // Implementar lógica para ver solicitud
        page.click("button:has-text('Ver')");
        page.waitForTimeout(500);
    }
    private void ver() {
        // Implementar lógica para ver solicitud
        page.click("button:has-text('Ver')");
        page.waitForTimeout(500);
    }

    private void versolicitud() {
        // Implementar lógica para auditar solicitud
        page.click("button:has-text('Auditar')");
        page.waitForTimeout(500);
    }
}