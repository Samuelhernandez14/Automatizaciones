package Module.Aseguramiento;

import Create.CreateAseguramiento;
import FiltrosBusquedad.FiltrosAseguramiento;
import com.microsoft.playwright.Page;

public class Reportes {
    private Page page;
    private FiltrosAseguramiento filtros;
    private CreateAseguramiento crear;

    public Reportes(Page page) {
        this.page = page;
        this.filtros = new FiltrosAseguramiento(page);
        this.crear = new CreateAseguramiento(page);
    }

    public void ejecutar(java.util.List<String> acciones) {
        try {
            for (String accion : acciones) {
                System.out.println("    • Ejecutando: " + accion);

                switch (accion) {
                    case "Filtros" :
                        filtros.Reportes();
                        System.out.println("      ✓ Filtros aplicados");
                        break;
                    case "Crear" :
                        crear.Reportes(page);
                        System.out.println("      ✓ Crear aplicados");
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