package Module.aseguramiento;


import Acciones.Edit.EditAseguramiento;
import Create.CreateAseguramiento;
import FiltrosBusquedad.FiltrosAseguramiento;
import com.microsoft.playwright.Page;
import Acciones.Ver.*;

public class afiliados {
    private Page page;
    private FiltrosAseguramiento filtros;
    private CreateAseguramiento crear;
    private EditAseguramiento editar;
    private VerAseguramiento ver;

    public afiliados(Page page) {
        this.page = page;
        this.filtros = new FiltrosAseguramiento(page);
        this.crear = new CreateAseguramiento(page);
        this.editar = new EditAseguramiento(page);
        this.ver = new VerAseguramiento(page);
    }

    public void ejecutar(java.util.List<String> acciones) {
        try {
            for (String accion : acciones) {
                System.out.println("    • Ejecutando: " + accion);

                switch (accion) {
                    case "Filtros":
                        filtros.Afiliados();
                        System.out.println("      ✓ Filtros aplicados");
                        break;
                    case "Crear":
                        crear.Afiliados(page);
                        System.out.println("      ✓ Anticipo creado");
                        break;
                    case "Ver":
                        ver.verAfiliados(page);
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