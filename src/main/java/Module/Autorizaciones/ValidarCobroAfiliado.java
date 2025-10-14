package Module.Autorizaciones;

import com.microsoft.playwright.Page;
import FiltrosBusquedad.FiltrosAutorizaciones;
import Create.CreateAutorizaciones;

public class ValidarCobroAfiliado {
    private Page page;
    private FiltrosAutorizaciones filtros;
    private CreateAutorizaciones crear;

    public ValidarCobroAfiliado(Page page) {
        this.page = page;
        this.filtros = new FiltrosAutorizaciones(page);
    }

    public void ejecutar(java.util.List<String> acciones) {
        try {
            for (String accion : acciones) {
                System.out.println("    • Ejecutando: " + accion);

                switch (accion) {
                    case "Busquedad Afiliado":
                        busquedadAfiliado();
                        System.out.println("      ✓ busquedadTecnoligia ejecutado");
                        break;
                    case "Busquedad Tecnologia ":
                        busquedadTecnoligia();
                        System.out.println("      ✓ Ver  ejecutado");
                        break;
                }
                page.waitForTimeout(1000);
            }
        } catch (Exception e) {
            System.err.println("      ✗ Error en Solicitudes: " + e.getMessage());
        }

    }

    private void busquedadAfiliado() {
        // Implementar lógica para ver solicitud
        page.click("button:has-text('Ver')");
        page.waitForTimeout(500);
    }
    private void busquedadTecnoligia() {
        // Implementar lógica para ver solicitud
        page.click("button:has-text('Ver')");
        page.waitForTimeout(500);
    }
}