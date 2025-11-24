package Module.ContratacionJuridica;

import Acciones.Documentos.DocumentosContratacionJuridica;
import Acciones.Edit.EditContratacionJuridica;
import Acciones.Ver.VerContratacionJuridica;
import Create.CreateContratacionJuridica;
import FiltrosBusquedad.FiltrosContratacionJuridica;
import com.microsoft.playwright.Page;

public class Procesos {
    private Page page;
    private FiltrosContratacionJuridica filtros;
    private CreateContratacionJuridica crear;
    private VerContratacionJuridica ver;
    private EditContratacionJuridica edit;
    private DocumentosContratacionJuridica documentos;

    public Procesos(Page page) {
        this.page = page;
        this.filtros = new FiltrosContratacionJuridica(page);
        this.crear = new CreateContratacionJuridica(page);
        this.ver = new VerContratacionJuridica(page);
        this.edit = new EditContratacionJuridica(page);
        this.documentos = new DocumentosContratacionJuridica(page);
    }

    public void ejecutar(java.util.List<String> acciones) {
        try {
            for (String accion : acciones) {
                System.out.println("    • Ejecutando: " + accion);

                switch (accion) {
                    case "Filtros" :
                        filtros.Procesos();
                        System.out.println("      ✓ Filtros aplicados");
                        break;
                    case "Crear" :
                        crear.Procesos(page);
                        System.out.println("      ✓ Crear aplicado");
                        break;
                    case "Ver" :
                        ver.Procesos();
                        System.out.println("      ✓ Ver aplicado");
                        break;
                    case "Editar" :
                        edit.Procesos();
                        System.out.println("      ✓ Edit aplicado");
                        break;
                    case "Documentos" :
                        documentos.Procesos();
                        System.out.println("      ✓ Documentos aplicado");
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
