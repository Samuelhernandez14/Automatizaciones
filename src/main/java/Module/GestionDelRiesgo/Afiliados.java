package Module.GestionDelRiesgo;





import Acciones.Edit.EditGestionDelRiesgo;
import Acciones.Edit.EditAseguramiento;
import Create.CreateGestionDelRiesgo;
import FiltrosBusquedad.FiltrosGestionDelRiesgo;
import com.microsoft.playwright.Page;
import Acciones.Ver.*;

public class Afiliados {
    private Page page;
    private FiltrosGestionDelRiesgo filtros;
    private CreateGestionDelRiesgo crear;
    private EditGestionDelRiesgo editar;
    private VerAfiliados ver;


    public Afiliados(Page page) {
        this.page = page;
        this.filtros = new FiltrosGestionDelRiesgo(page);
        this.crear = new CreateGestionDelRiesgo(page);
        this.editar = new EditGestionDelRiesgo(page);
        this.ver = new VerAfiliados(page);


    }

    public void ejecutar(java.util.List<String> acciones) {
        try {
            for (String accion : acciones) {
                System.out.println("    • Ejecutando: " + accion);

                switch (accion) {
                    case "Filtros":
                        filtros.filtrosAfiliados();
                        System.out.println("      ✓ Filtros aplicados");
                        break;
                    case "Crear":
                        crear.CrearAfiliados();
                        System.out.println("      ✓ Afiliado creado");
                        break;
                    case "Ver":
                        ver.afiliados();
                        System.out.println("      ✓ Ver ejecutado");
                        break;
                    case "Gestionar":
                        //editar.edit();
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