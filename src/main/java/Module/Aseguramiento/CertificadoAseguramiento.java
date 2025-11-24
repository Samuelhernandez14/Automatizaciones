package Module.Aseguramiento;

import Acciones.Imprimir.ImprimirAseguramiento;
import FiltrosBusquedad.FiltrosAseguramiento;
import com.microsoft.playwright.Page;

public class CertificadoAseguramiento {
    private Page page;
    private FiltrosAseguramiento filtros;
    private ImprimirAseguramiento imprimir;

    public CertificadoAseguramiento(Page page) {
        this.page = page;
        this.filtros = new FiltrosAseguramiento(page);
        this.imprimir = new ImprimirAseguramiento(page);
    }

    public void ejecutar(java.util.List<String> acciones) {
        try {
            for (String accion : acciones) {
                System.out.println("    • Ejecutando: " + accion);

                switch (accion) {
                    case "Filtros":
                        filtros.CertificadoAseguramiento();
                        System.out.println("      ✓ Filtros aplicados");
                        break;
                    case "Imprimir":
                        imprimir.ImprimirCertificadoAseguramiento();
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
