package Module.Aseguramiento;


import Acciones.Edit.EditAseguramiento;
import Create.CreateAseguramiento;
import FiltrosBusquedad.FiltrosAseguramiento;
import com.microsoft.playwright.Page;
import Acciones.Ver.*;
import Acciones.Imprimir.ImprimirAseguramiento;
import Acciones.Delete.DeleteAseguramiento;
import Upload.UploadAseguramiento;

public class Afiliados_aseg {
    private Page page;
    private FiltrosAseguramiento filtros;
    private CreateAseguramiento crear;
    private EditAseguramiento editar;
    private VerAseguramiento ver;
    private ImprimirAseguramiento imprimir;
    private DeleteAseguramiento delete;
    private UploadAseguramiento upload;

    public Afiliados_aseg(Page page) {
        this.page = page;
        this.filtros = new FiltrosAseguramiento(page);
        this.crear = new CreateAseguramiento(page);
        this.editar = new EditAseguramiento(page);
        this.ver = new VerAseguramiento(page);
        this.imprimir = new ImprimirAseguramiento(page);
        this.delete = new DeleteAseguramiento(page);
        this.upload = new UploadAseguramiento(page);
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
                        System.out.println("      ✓ Afiliado creado");
                        break;
                    case "Ver":
                        ver.verAfiliados(page);
                        System.out.println("      ✓ Ver ejecutado");
                        break;
                    case "Editar":
                        editar.EditAfiliados(page);
                        System.out.println("      ✓ Editar ejecutado");
                        break;
                    case "Descargar Archivos":
                        imprimir.ImprimirAfiliados(page);
                        System.out.println("      ✓ Archivos descargados");
                        break;
                    case "Reportes":
                        imprimir.ImprimirReportesAfiliado(page);
                        System.out.println("      ✓ Reportes ejecutado");
                        break;
                    case "Borrar":
                        delete.DeleteAfiliados(page);
                        System.out.println("      ✓ Borrar ejecutado");
                        break;
                    case "Upload":
                        upload.UploadAfiliado(page);
                        System.out.println("      ✓ Upload ejecutado");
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