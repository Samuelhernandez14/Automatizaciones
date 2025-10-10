package Module.Aseguramiento;

import Busqueda.BusquedaAseguramiento;
import com.microsoft.playwright.Page;

public class ConsultarAfiliado {
    private Page page;
    private BusquedaAseguramiento busqueda;

    public ConsultarAfiliado(Page page) {
        this.page = page;
        this.busqueda = new BusquedaAseguramiento(page);
    }

    public void ejecutar(java.util.List<String> acciones) {
        try {
            for (String accion : acciones) {
                System.out.println("    • Ejecutando: " + accion);

                switch (accion) {
                    case "Busqueda":
                        busqueda.consultarAfiliado(page);
                        System.out.println("      ✓ Busqueda aplicada");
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
