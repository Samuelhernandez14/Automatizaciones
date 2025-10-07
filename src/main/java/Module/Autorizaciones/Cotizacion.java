package Module.Autorizaciones;

import com.microsoft.playwright.Page;
import Login.Login;
import FiltrosBusquedad.FiltrosAutorizaciones;
import Create.CreateGestionDelRiesgo;
import Acciones.Edit.EdirGestionDelRiesgo;

public class Cotizacion {
    private Page page;
    private Login login;
    private FiltrosAutorizaciones filtros;

    public Cotizacion(Page page) {
        this.page = page;
        this.login = new Login(page);
    }

    public void ejecutar(java.util.List<String> acciones) {
        try {
            // Navegación inicial al módulo
            login.navegarAModulo("Gestión del Riesgo", "Rutas de Atencion Integral en");

            for (String accion : acciones) {
                System.out.println("    • Ejecutando: " + accion);

                switch (accion) {
                    case "Filtros":
                        filtros.filtrosCotizaciones();
                        System.out.println("      ✓ Filtros aplicados");
                        break;
                    case "Ver Solicitud":
                        verSolicitud();
                        System.out.println("      ✓ Solicitud visualizada");
                        break;
                    case "Gestionar":
                        gestionar();
                        System.out.println("      ✓ Gestión ejecutada");
                        break;
                    case "Rechazar":
                        rechazar();
                        System.out.println("      ✓ Cotización rechazada");
                        break;
                    case "Ver Bitácoras":
                        verBitacoras();
                        System.out.println("      ✓ Bitácoras consultadas");
                        break;
                }
                page.waitForTimeout(1000);
            }

            System.out.println("✅ Cotizaciones completadas exitosamente!");

        } catch (Exception e) {
            System.err.println("      ✗ Error en Cotizaciones: " + e.getMessage());
            throw e;
        }
    }

    private void verSolicitud() {
        // Implementar lógica para ver solicitud
        page.click("button:has-text('Ver Solicitud')");
        page.waitForTimeout(500);
    }

    private void gestionar() {
        // Implementar lógica para gestionar cotización
        page.click("button:has-text('Gestionar')");
        page.waitForTimeout(500);
    }

    private void rechazar() {
        // Implementar lógica para rechazar cotización
        page.click("button:has-text('Rechazar')");
        page.waitForTimeout(500);
    }

    private void verBitacoras() {
        // Implementar lógica para ver bitácoras
        page.click("button:has-text('Bitácoras')");
        page.waitForTimeout(500);
    }
}