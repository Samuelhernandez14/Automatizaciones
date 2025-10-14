package Module.Autorizaciones;

import com.microsoft.playwright.Page;
import FiltrosBusquedad.FiltrosAutorizaciones;
import Create.CreateAutorizaciones;

public class CargaEntregaSinAutorizaciones {
    private Page page;
    private FiltrosAutorizaciones filtros;
    private CreateAutorizaciones crear;

    public CargaEntregaSinAutorizaciones(Page page) {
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
                    case "Crear":
                        crear();
                        System.out.println("      ✓ Crear ejecutado");
                        break;
                    case "Ver sucesos":
                        versucesos();
                        System.out.println("      ✓ Ver sucesos ejecutado");
                        break;
                    case "Descargar Archivos":
                        descargararchivos();
                        System.out.println("      ✓ Descargar Archivos ejecutado");
                        break;
                }
                page.waitForTimeout(1000);
            }
        } catch (Exception e) {
            System.err.println("      ✗ Error en Solicitudes: " + e.getMessage());
        }

    }

    private void crear() {
        // Implementar lógica para ver solicitud
        page.click("button:has-text('Ver')");
        page.waitForTimeout(500);
    }
    private void versucesos() {
        // Implementar lógica para ver solicitud
        page.click("button:has-text('Ver')");
        page.waitForTimeout(500);
    }

    private void descargararchivos() {
        // Implementar lógica para auditar solicitud
        page.click("button:has-text('Auditar')");
        page.waitForTimeout(500);
    }

}