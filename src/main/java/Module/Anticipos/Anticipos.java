package Module.Anticipos;

import com.microsoft.playwright.Page;
import FiltrosBusquedad.FiltroAnticipos;
import Create.CreateAnticipos;
import Acciones.Edit.EditAnticipos;

public class Anticipos {
    private Page page;
    private FiltroAnticipos filtros;
    private CreateAnticipos crear;
    private EditAnticipos editar;

    public Anticipos(Page page) {
        this.page = page;
        this.filtros = new FiltroAnticipos(page);
        this.crear = new CreateAnticipos(page);
        this.editar = new EditAnticipos(page);
    }

    public void ejecutar(java.util.List<String> acciones) {
        try {
            for (String accion : acciones) {
                System.out.println("    • Ejecutando: " + accion);

                switch (accion) {
                    case "Filtros":
                        filtros.filtroAnticipos();
                        System.out.println("      ✓ Filtros aplicados");
                        break;
                    case "Crear":
                        crear.crearAnticipoCompleto();
                        System.out.println("      ✓ Anticipo creado");
                        break;
                    case "Ver":
                        ver();
                        System.out.println("      ✓ Ver ejecutado");
                        break;
                    case "Gestionar":
                        editar.edit();
                        System.out.println("      ✓ Gestionar ejecutado");
                        break;
                    case "Descargar Archivos":
                        descargarArchivos();
                        System.out.println("      ✓ Archivos descargados");
                        break;
                    case "Devolver":
                        devolver();
                        System.out.println("      ✓ Devolver ejecutado");
                        break;
                    case "Autorizar":
                        autorizar();
                        System.out.println("      ✓ Autorizar ejecutado");
                        break;
                    case "Cancelar":
                        cancelar();
                        System.out.println("      ✓ Cancelar ejecutado");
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