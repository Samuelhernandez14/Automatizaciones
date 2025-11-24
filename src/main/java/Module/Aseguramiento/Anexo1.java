package Module.Aseguramiento;

import Acciones.Gestionar.GestionarAseguramiento;
import Create.CreateAseguramiento;
import FiltrosBusquedad.FiltrosAseguramiento;
import com.microsoft.playwright.Page;

public class Anexo1 {
    private Page page;
    private FiltrosAseguramiento filtros;
    private CreateAseguramiento crear;
    private GestionarAseguramiento gestionar;

    public Anexo1(Page page) {
        this.page = page;
        this.filtros = new FiltrosAseguramiento(page);
        this.crear = new CreateAseguramiento(page);
        this.gestionar = new GestionarAseguramiento(page);
    }

    public void ejecutar(java.util.List<String> acciones) {
        try {
            for (String accion : acciones) {
                System.out.println("    • Ejecutando: " + accion);

                switch (accion) {
                    case "Filtros" :
                        filtros.Anexo1();
                        System.out.println("      ✓ Filtros aplicados");
                        break;
                    case "Crear" :
                        crear.Anexo1(page);
                        System.out.println("      ✓ Crear aplicado");
                        break;
                    case "Gestionar" :
                        gestionar.Anexo1();
                        System.out.println("      ✓ Gestionar aplicado");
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
